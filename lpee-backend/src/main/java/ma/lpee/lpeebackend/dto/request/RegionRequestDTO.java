package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegionRequestDTO {
    @NotBlank(message = "Le code région est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N}]+(?:-[\\p{L}\\p{N}]+)*)$",
            message = "Le code région doit contenir au moins une lettre et uniquement des lettres, chiffres ou tirets"
    )
    private String codeRegion;

    @NotBlank(message = "Le nom de la région est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L} '\u2019-]+)$",
            message = "Le nom de la région doit contenir des lettres et uniquement des espaces, tirets ou apostrophes"
    )
    private String nomRegion;

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion == null ? null : codeRegion.trim();
    }

    public void setNomRegion(String nomRegion) {
        this.nomRegion = nomRegion == null ? null : nomRegion.trim();
    }
}
