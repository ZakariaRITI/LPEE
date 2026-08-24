package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class EquipementRequestDTO {
    @NotNull(message = "L'ID de la marque est obligatoire")
    @Positive(message = "Veuillez sélectionner une marque valide")
    private Long idMarque;

    @NotBlank(message = "Le numéro de série est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|[\\p{L}\\p{N}]+(?:[-._/][\\p{L}\\p{N}]+)*)$",
            message = "Le numéro de série doit contenir uniquement des lettres, chiffres, tirets, points, barres obliques ou tirets bas"
    )
    private String numeroSerie;

    @NotBlank(message = "La désignation est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/\\-]+)$",
            message = "La désignation doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String designation;

    @NotBlank(message = "Le modèle est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*[\\p{L}\\p{N}])[\\p{L}\\p{N} '&\u2019.,+()/_\\-]+)$",
            message = "Le modèle doit contenir des lettres ou des chiffres et uniquement des caractères valides"
    )
    private String modele;
    private Boolean etalonnageRequis;

    @Pattern(
            regexp = "^(?=.*\\p{L})[\\p{L}\\p{N} '\u2019-]+$",
            message = "La périodicité d'étalonnage doit contenir une durée ou un libellé valide"
    )
    private String periodiciteEtalonnage;

    @Pattern(
            regexp = "^(?:Actif|Inactif)$",
            message = "Le statut de l'équipement est invalide"
    )
    private String statut;

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie == null ? null : numeroSerie.trim();
    }

    public void setDesignation(String designation) {
        this.designation = normalizeText(designation);
    }

    public void setModele(String modele) {
        this.modele = normalizeText(modele);
    }

    public void setPeriodiciteEtalonnage(String periodiciteEtalonnage) {
        String normalized = normalizeText(periodiciteEtalonnage);
        this.periodiciteEtalonnage = normalized == null || normalized.isEmpty() ? null : normalized;
    }

    @AssertTrue(message = "La périodicité d'étalonnage est obligatoire lorsque l'étalonnage est requis et doit rester vide sinon")
    public boolean isEtalonnageCoherent() {
        return Boolean.TRUE.equals(etalonnageRequis)
                ? periodiciteEtalonnage != null
                : periodiciteEtalonnage == null;
    }

    private String normalizeText(String value) {
        return value == null ? null : value.trim().replaceAll("\\s+", " ");
    }
}
