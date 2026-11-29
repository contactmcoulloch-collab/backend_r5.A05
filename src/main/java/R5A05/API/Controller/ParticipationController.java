package R5A05.API.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import R5A05.API.Modele.Participation;
import R5A05.API.Repository.ParticipationRepository;

@RestController
public class ParticipationController {

        private final ParticipationRepository participationRepository;

        public ParticipationController(
                        ParticipationRepository participationRepository) {
                this.participationRepository = participationRepository;
        }

        // GET /participations
        @GetMapping("/participations")
        public ResponseEntity<List<Participation>> getAllParticipations() {
                return ResponseEntity.ok(participationRepository.findAll());
        }

        // GET /participations/rencontre/{rencontreId}
        @GetMapping("/participations/rencontre/{id}")
        public List<Participation> getByRencontre(@PathVariable Integer id) {
                return participationRepository.findByRencontreId(id);
        }

        // GET /ParticipationAPI.php?id=...&idJoueur=...
        @GetMapping({ "/ParticipationAPI.php", "/participations/ParticipationAPI" })
        public ResponseEntity<Boolean> joueurDejaSurFeuilleDeMatch(
                        @RequestParam Integer id,
                        @RequestParam Integer idJoueur) {

                boolean existe = participationRepository
                                .estInscritJoeurRencontre(id, idJoueur);

                return ResponseEntity.ok(existe);
        }

        // POST /participation
        @PostMapping({ "/participation", "/participations/participation" })
        public ResponseEntity<Participation> ajouterParticipation(
                        @RequestBody Participation nouvelleParticipation) {

                boolean existe = participationRepository.estInscritJoeurRencontre(
                                nouvelleParticipation.getRencontre_id(),
                                nouvelleParticipation.getJoueur_id());

                if (existe) {
                        throw new ResponseStatusException(
                                        HttpStatus.CONFLICT,
                                        "Ce joueur participe déjà à cette rencontre");
                }

                Participation participationEnregistree = participationRepository.save(nouvelleParticipation);

                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(participationEnregistree);
        }

        // PUT /participation/{id}
        @PutMapping({ "/participation/{id}", "/participations/participation/{id}" })
        public ResponseEntity<Participation> modifierParticipation(
                        @PathVariable Integer id,
                        @RequestBody Participation donnees) {

                Participation participation = trouverParticipation(id);

                participation.setPoste(donnees.getPoste());
                participation.setTitulaire_ou_remplacant(
                                donnees.getTitulaire_ou_remplacant());
                participation.setJoueur_id(donnees.getJoueur_id());

                Participation participationModifiee = participationRepository.save(participation);

                return ResponseEntity.ok(participationModifiee);
        }

        // DELETE /participation/{id}
        @DeleteMapping({ "/participation/{id}", "/participations/participation/{id}" })
        public ResponseEntity<Void> supprimerParticipation(
                        @PathVariable Integer id) {

                Participation participation = trouverParticipation(id);
                participationRepository.delete(participation);

                return ResponseEntity.ok().build();
        }

        // PATCH /performances/{id}
        @PatchMapping({ "/performances/{id}", "/participations/performances/{id}" })
        public ResponseEntity<Participation> modifierPerformance(
                        @PathVariable Integer id,
                        @RequestBody Participation donnees) {

                Participation participation = trouverParticipation(id);
                participation.setNote_performance(donnees.getNote_performance());

                Participation participationModifiee = participationRepository.save(participation);

                return ResponseEntity.ok(participationModifiee);
        }

        // DELETE /performances/{id}
        @DeleteMapping({ "/performances/{id}", "/participations/performances/{id}" })
        public ResponseEntity<Void> supprimerPerformance(
                        @PathVariable Integer id) {

                Participation participation = trouverParticipation(id);
                participation.setNote_performance(0);
                participationRepository.save(participation);

                return ResponseEntity.ok().build();
        }

        private Participation trouverParticipation(Integer id) {
                return participationRepository.findById(id)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "Participation introuvable"));
        }
}