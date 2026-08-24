package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class EssaiParametreRequestDTO {
    @NotNull(message = "L'ID de l'essai est obligatoire")
    @Positive(message = "L'ID de l'essai est invalide")
    private Long idEssai;

    @NotNull(message = "L'ID du paramètre est obligatoire")
    @Positive(message = "L'ID du paramètre est invalide")
    private Long idParametre;

    private BigDecimal valeurCible;
    @Pattern(regexp = "^(?:ACTIF|INACTIF)$", message = "Le statut de l'association est invalide")
    private String statut;

}
