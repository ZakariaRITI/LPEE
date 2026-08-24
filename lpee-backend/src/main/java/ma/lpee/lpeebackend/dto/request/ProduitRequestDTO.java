package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProduitRequestDTO {
    @NotNull(message = "L'ID de la famille est obligatoire")
    @Positive(message = "Veuillez sélectionner une famille de produit valide")
    private Long idFamille;

    @NotBlank(message = "Le code produit est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N}]+(?:-[\\p{L}\\p{N}]+)*)$",
            message = "Le code produit doit contenir au moins une lettre et uniquement des lettres, chiffres ou tirets"
    )
    private String codeProduit;

    @NotBlank(message = "Le nom du produit est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '\u2019-]+)$",
            message = "Le nom du produit doit contenir au moins une lettre et uniquement des lettres, chiffres, espaces, tirets ou apostrophes"
    )
    private String nomProduit;

    public void setCodeProduit(String codeProduit) {
        this.codeProduit = codeProduit == null ? null : codeProduit.trim();
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit == null ? null : nomProduit.trim().replaceAll("\\s+", " ");
    }
}
