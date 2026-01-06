package ma.hakim.msemploye.Mappers;

import ma.hakim.msemploye.DTOs.EmprunteurRequestDTO;
import ma.hakim.msemploye.DTOs.EmprunteurResponseDTO;
import ma.hakim.msemploye.Entities.Emprunteur;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmprunteurMapper {
    EmprunteurResponseDTO toResponseDto(Emprunteur emprunteur);
    Emprunteur toEntity(EmprunteurRequestDTO dto);
}
