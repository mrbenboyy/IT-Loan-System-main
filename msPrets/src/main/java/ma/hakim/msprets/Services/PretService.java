package ma.hakim.msprets.Services;

import ma.hakim.msprets.DTOs.PretRequestDTO;
import ma.hakim.msprets.DTOs.PretResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface PretService {
    PretResponseDTO creerPret(PretRequestDTO dto);
    PretResponseDTO getPretById(Long id);
    List<PretResponseDTO> getAllPrets();
    List<PretResponseDTO> getPretsByEmprunteur(Long emprunteurId);
}
