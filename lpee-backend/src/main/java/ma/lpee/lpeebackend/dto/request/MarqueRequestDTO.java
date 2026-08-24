package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class MarqueRequestDTO {
    @NotBlank(message = "Le nom de la marque est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/\\-]+)$",
            message = "Le nom de la marque doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String nomMarque;

    @NotBlank(message = "Le nom du fabricant est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/\\-]+)$",
            message = "Le nom du fabricant doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String nomFabricant;

    public void setNomMarque(String nomMarque) {
        this.nomMarque = normalizeName(nomMarque);
    }

    public void setNomFabricant(String nomFabricant) {
        this.nomFabricant = normalizeName(nomFabricant);
    }

    private String normalizeName(String value) {
        return value == null ? null : value.trim().replaceAll("\\s+", " ");
    }
}
