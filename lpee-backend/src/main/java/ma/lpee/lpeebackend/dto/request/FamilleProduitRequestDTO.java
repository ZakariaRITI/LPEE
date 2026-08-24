package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class FamilleProduitRequestDTO {
    @NotBlank(message = "Le code famille est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N}]+(?:-[\\p{L}\\p{N}]+)*)$",
            message = "Le code famille doit contenir au moins une lettre et uniquement des lettres, chiffres ou tirets"
    )
    private String codeFamille;

    @NotBlank(message = "Le nom de la famille est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L} '\u2019-]+)$",
            message = "Le nom de la famille doit contenir des lettres et uniquement des espaces, tirets ou apostrophes"
    )
    private String nomFamille;

    public void setCodeFamille(String codeFamille) {
        this.codeFamille = codeFamille == null ? null : codeFamille.trim();
    }

    public void setNomFamille(String nomFamille) {
        this.nomFamille = nomFamille == null ? null : nomFamille.trim().replaceAll("\\s+", " ");
    }
}
