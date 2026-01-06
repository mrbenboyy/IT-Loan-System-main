package ma.hakim.msemploye.Repos;

import ma.hakim.msemploye.Entities.Emprunteur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmprunteurRepository extends JpaRepository<Emprunteur, Long> {
    boolean existsByEmail(String email);

    Optional<Emprunteur> findByEmail(String email);
}
