package R5A05.API.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import R5A05.API.Modele.Rencontre;

// This will be AUTO IMPLEMENTED by Spring into a Bean called userRepository
// CRUD refers Create, Read, Update, Delete

public interface RencontreRepository extends JpaRepository<Rencontre, Integer> {

}