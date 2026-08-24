package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ParametreRequestDTO {
    @NotBlank(message = "Le nom du paramètre est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/%°\\-]+)$",
            message = "Le nom du paramètre doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String nomParametre;

    @NotBlank(message = "L'unité du paramètre est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*[\\p{L}\\p{N}%°µμΩ])[\\p{L}\\p{N} %°µμΩ·×^²³⁰¹⁴⁵⁶⁷⁸⁹⁻⁺√()\\[\\]/.,_\\-]+)$",
            message = "L'unité du paramètre doit respecter un format d'unité de mesure valide"
    )
    private String uniteParametre;

    public void setNomParametre(String nomParametre) {
        this.nomParametre = normalizeText(nomParametre);
    }

    public void setUniteParametre(String uniteParametre) {
        this.uniteParametre = normalizeText(uniteParametre);
    }

    private String normalizeText(String value) {
        return value == null ? null : value.trim().replaceAll("\\s+", " ");
    }
}
