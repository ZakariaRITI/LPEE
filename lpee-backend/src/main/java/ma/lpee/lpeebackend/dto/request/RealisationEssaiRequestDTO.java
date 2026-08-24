package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDate;

@Data
public class RealisationEssaiRequestDTO {
    @NotNull(message = "L'ID de l'unité est obligatoire")
    @Positive(message = "L'ID de l'unité est invalide")
    private Long idUnite;

    @NotNull(message = "L'ID de l'essai est obligatoire")
    @Positive(message = "L'ID de l'essai est invalide")
    private Long idEssai;

    private LocalDate dateRealisation;
    @Pattern(regexp = "^(?:ACTIF|INACTIF)$", message = "Le statut de la réalisation est invalide")
    private String statut;

}
