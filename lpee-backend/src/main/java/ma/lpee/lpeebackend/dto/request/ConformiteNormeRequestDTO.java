package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ConformiteNormeRequestDTO {
    @NotNull(message = "L'ID de l'essai est obligatoire")
    @Positive(message = "L'ID de l'essai est invalide")
    private Long idEssai;

    @NotNull(message = "L'ID de la norme est obligatoire")
    @Positive(message = "L'ID de la norme est invalide")
    private Long idNorme;

    private String statutConformite;
    private LocalDate dateEvaluation;
    @Pattern(regexp = "^(?:ACTIF|INACTIF)$", message = "Le statut de l'association est invalide")
    private String statut;

}
