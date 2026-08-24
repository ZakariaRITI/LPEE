package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class NormeRequestDTO {

    @NotBlank(message = "Le numéro de norme est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*[\\p{L}\\p{N}])[\\p{L}\\p{N} ._:/\\-]+)$",
            message = "Le numéro de norme doit contenir des lettres ou des chiffres et uniquement des caractères valides"
    )
    private String numeroNorme;

    @NotBlank(message = "Le code norme est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|[\\p{L}\\p{N}]+(?:[-._/:][\\p{L}\\p{N}]+)*)$",
            message = "Le code norme doit contenir des lettres ou des chiffres et respecter un format de code valide"
    )
    private String codeNorme;

    @NotBlank(message = "Le nom de la norme est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/:\\-]+)$",
            message = "Le nom de la norme doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String nomNorme;

    @NotNull(message = "L'organisme est obligatoire")
    @Positive(message = "Veuillez sélectionner un organisme valide")
    private Long idOrganisme;

    @PositiveOrZero(message = "Saisissez une année valide")
    private Integer annee;

    @Pattern(
            regexp = "^(?:Actif|Inactif)$",
            message = "Le statut de la norme est invalide"
    )
    private String statut;

    public void setNumeroNorme(String numeroNorme) {
        this.numeroNorme = normalizeText(numeroNorme);
    }

    public void setCodeNorme(String codeNorme) {
        this.codeNorme = codeNorme == null ? null : codeNorme.trim();
    }

    public void setNomNorme(String nomNorme) {
        this.nomNorme = normalizeText(nomNorme);
    }

    private String normalizeText(String value) {
        return value == null ? null : value.trim().replaceAll("\\s+", " ");
    }
}
