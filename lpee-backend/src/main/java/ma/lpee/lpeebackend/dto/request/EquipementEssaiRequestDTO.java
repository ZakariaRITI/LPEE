package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EquipementEssaiRequestDTO {
    @NotNull(message = "L'ID de l'essai est obligatoire")
    @Positive(message = "L'ID de l'essai est invalide")
    private Long idEssai;

    @NotNull(message = "L'ID de l'équipement est obligatoire")
    @Positive(message = "L'ID de l'équipement est invalide")
    private Long idEquipement;

    private LocalDate dateUtilisationDebut;
    private LocalDate dateUtilisationFin;
    @Pattern(regexp = "^(?:ACTIF|INACTIF)$", message = "Le statut de l'association est invalide")
    private String statut;

}
