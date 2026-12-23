package R5A05.API.Controller;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import R5A05.API.Modele.Rencontre;
import R5A05.API.Repository.RencontreRepository;

@RestController
@RequestMapping("/rencontres")
public class RencontreController {

    private final RencontreRepository rencontreRepository;

    public RencontreController(RencontreRepository rencontreRepository) {
        this.rencontreRepository = rencontreRepository;
    }

    // Récupérer toutes les rencontres
    @GetMapping
    public ResponseEntity<List<Rencontre>> getAllRencontres() {
        return ResponseEntity.ok(rencontreRepository.findAll());
    }

    // Récupérer une rencontre par son identifiant
    @GetMapping("/{id}")
    public ResponseEntity<Rencontre> getOneRencontre(
            @PathVariable Integer id) {

        return ResponseEntity.ok(trouverRencontre(id));
    }

    // Ajouter une rencontre
    @PreAuthorize("hasRole('ENTRAINEUR')")
    @PostMapping
    public ResponseEntity<Rencontre> ajoutRencontre(
            @RequestBody Rencontre nouvelleRencontre) {

        if (nouvelleRencontre.getDate_heure() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La date de la rencontre est obligatoire"
            );
        }

        if (!nouvelleRencontre.getDate_heure()
                .after(new Timestamp(System.currentTimeMillis()))) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La date de la rencontre doit être dans le futur"
            );
        }

        Rencontre rencontreEnregistree =
                rencontreRepository.save(nouvelleRencontre);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(rencontreEnregistree);
    }

    @PreAuthorize("hasRole('ENTRAINEUR')")
    // Supprimer une rencontre
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delOneRencontre(
            @PathVariable Integer id) {

        Rencontre rencontre = trouverRencontre(id);

        if (rencontre.getResultat() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Impossible de supprimer une rencontre ayant un résultat"
            );
        }

        rencontreRepository.delete(rencontre);
        return ResponseEntity.ok().build();
    }

    // Modifier une rencontre
    @PreAuthorize("hasRole('ENTRAINEUR')")
    @PutMapping("/{id}")
    public ResponseEntity<Rencontre> updateOneRencontre(
            @PathVariable Integer id,
            @RequestBody Rencontre donnees) {

        Rencontre rencontre = trouverRencontre(id);

        if (donnees.getDate_heure() == null ||
                !donnees.getDate_heure()
                        .after(new Timestamp(System.currentTimeMillis()))) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La date de la rencontre doit être dans le futur"
            );
        }

        rencontre.setDate_heure(donnees.getDate_heure());
        rencontre.setEquipe_adverse(donnees.getEquipe_adverse());
        rencontre.setAdresse(donnees.getAdresse());
        rencontre.setLieu(donnees.getLieu());

        Rencontre rencontreEnregistree =
                rencontreRepository.save(rencontre);

        return ResponseEntity.ok(rencontreEnregistree);
    }

    // Enregistrer ou modifier le résultat d'une rencontre
    @PreAuthorize("hasRole('ENTRAINEUR')")
    @PatchMapping("/{id}")
    public ResponseEntity<Rencontre> enregistrerResultat(
            @PathVariable Integer id,
            @RequestBody Rencontre donnees) {

        Rencontre rencontre = trouverRencontre(id);
        rencontre.setResultat(donnees.getResultat());

        Rencontre rencontreEnregistree =
                rencontreRepository.save(rencontre);

        return ResponseEntity.ok(rencontreEnregistree);
    }

    private Rencontre trouverRencontre(Integer id) {
        return rencontreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Rencontre introuvable"
                ));
    }
}
