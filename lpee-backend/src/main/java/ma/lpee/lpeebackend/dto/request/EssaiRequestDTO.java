package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EssaiRequestDTO {
    @NotNull(message = "L'ID du produit est obligatoire")
    @Positive(message = "Veuillez sélectionner un produit valide")
    private Long idProduit;

    @NotBlank(message = "Le numéro d'essai est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|[\\p{L}\\p{N}]+(?:[-._/][\\p{L}\\p{N}]+)*)$",
            message = "Le numéro d'essai doit respecter un format de code valide"
    )
    private String numeroEssai;

    @NotBlank(message = "Le libellé est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/%°:/\\-]+)$",
            message = "Le libellé doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String libelle;

    @Pattern(
            regexp = "^(?:|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,;:+()/%°!?/\\-]+)$",
            message = "La description doit contenir un texte valide"
    )
    private String description;
    private LocalDate dateEssai;

    @NotNull(message = "L'étalonnage doit être renseigné")
    private Boolean etalonnage;

    @Pattern(
            regexp = "^(?:ACTIF|INACTIF)$",
            message = "Le statut de l'essai est invalide"
    )
    private String statut;

    public void setNumeroEssai(String numeroEssai) {
        this.numeroEssai = numeroEssai == null ? null : numeroEssai.trim();
    }

    public void setLibelle(String libelle) {
        this.libelle = normalizeText(libelle);
    }

    public void setDescription(String description) {
        String normalized = normalizeText(description);
        this.description = normalized == null || normalized.isEmpty() ? null : normalized;
    }

    private String normalizeText(String value) {
        return value == null ? null : value.trim().replaceAll("\\s+", " ");
    }
}
