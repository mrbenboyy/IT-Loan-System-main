package ma.hakim.msmateriel.Repo;

import ma.hakim.msmateriel.Entities.Material;
import ma.hakim.msmateriel.Enums.EtatMateriel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaterielRepository extends JpaRepository<Material, Long> {

    boolean existsByNumeroSerie(String numeroSerie);

    Optional<Material> findByNumeroSerie(String numeroSerie);

    List<Material> findByEtatMateriel(EtatMateriel etatMateriel);
}