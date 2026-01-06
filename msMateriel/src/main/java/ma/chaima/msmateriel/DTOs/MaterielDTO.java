package ma.hakim.msmateriel.DTOs;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.hakim.msmateriel.Enums.EtatMateriel;
import ma.hakim.msmateriel.Enums.TypeMateriel;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MaterielDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String type;
    private String marque;
    private String modele;
    private String numeroSerie;
    private String localisation;

    private TypeMateriel typeMateriel;
    private EtatMateriel etatMateriel;
}
