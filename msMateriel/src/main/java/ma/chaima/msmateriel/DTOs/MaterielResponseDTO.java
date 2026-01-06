package ma.hakim.msmateriel.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.hakim.msmateriel.Entities.Material;
import ma.hakim.msmateriel.Enums.EtatMateriel;
import ma.hakim.msmateriel.Enums.TypeMateriel;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterielResponseDTO {
    private Long id;
    private TypeMateriel typeMateriel;
    private String marque;
    private String modele;
    private String numeroSerie;
    private EtatMateriel etatMateriel;
    private String localisation;
}
