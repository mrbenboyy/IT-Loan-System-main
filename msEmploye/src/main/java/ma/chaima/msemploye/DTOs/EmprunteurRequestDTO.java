package ma.hakim.msemploye.DTOs;

import lombok.Data;
import ma.hakim.msemploye.Enums.TypeEmprunteur;

@Data
public class EmprunteurRequestDTO {
    private String nom;
    private String email;
    private String departement;
    private String telephone;
    private TypeEmprunteur type;
}
