package R5A05.API.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import R5A05.API.Modele.Commentaire;
import R5A05.API.Modele.Participation;

// This will be AUTO IMPLEMENTED by Spring into a Bean called userRepository
// CRUD refers Create, Read, Update, Delete

public interface ParticipationRepository extends JpaRepository<Participation, Integer> {
    default List<Participation> findByRencontreId(Integer idRencontre){
        List<Participation> allPart = findAll();
        List<Participation> PartRencontre = new ArrayList<>();
        for (Participation participation : allPart){
            if (participation.getRencontre_id() == idRencontre){
                PartRencontre.add(participation);
            }
        }
        return PartRencontre;
    }

    default boolean estInscritJoeurRencontre(Integer idRencontre, Integer idJoueur){
        List<Participation> PartRencontre = this.findByRencontreId(idRencontre);
        for (Participation participation : PartRencontre){
            if (participation.getJoueur_id() == idJoueur){
                return true;
            }
        }
        return false;
    }
}