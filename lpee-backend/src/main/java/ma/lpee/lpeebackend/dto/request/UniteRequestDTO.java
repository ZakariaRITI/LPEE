package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class UniteRequestDTO {
    @NotNull(message = "L'ID de la région est obligatoire")
    private Long idRegion;

    @NotBlank(message = "Le code unité est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N}]+(?:-[\\p{L}\\p{N}]+)*)$",
            message = "Le code unité doit contenir au moins une lettre et uniquement des lettres, chiffres ou tirets"
    )
    private String codeUnite;

    @NotBlank(message = "Le nom de l'unité est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '\u2019/-]+)$",
            message = "Le nom de l'unité doit contenir au moins une lettre"
    )
    private String nomUnite;

    @NotBlank(message = "Le type d'unité est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|Régionale|Spécialisée)$",
            message = "Veuillez sélectionner un type d'unité valide"
    )
    private String typeUnite;

    @Pattern(
            regexp = "^(?:|(?=.*\\p{L})[\\p{L} '\u2019-]+)$",
            message = "La ville doit contenir un nom valide"
    )
    private String ville;

    @Pattern(
            regexp = "^(?:|(?=.*\\p{L})[\\p{L}\\p{N} '\u2019,./°#()-]+)$",
            message = "L'adresse doit contenir une adresse valide"
    )
    private String adresse;

    @Pattern(
            regexp = "^(?:|(?=(?:\\D*\\d){8,15}\\D*$)\\+?[0-9 ().-]+)$",
            message = "Veuillez saisir un numéro de téléphone valide"
    )
    private String telephone;

    @PositiveOrZero(message = "Saisissez un nombre entier positif ou nul")
    private Integer nbrOperateurSaisie;

    @PositiveOrZero(message = "Saisissez un nombre entier positif ou nul")
    private Integer nbrResponsableDossier;

    @PositiveOrZero(message = "Saisissez un nombre entier positif ou nul")
    private Integer nbrResponsableLaboratoire;

    @PositiveOrZero(message = "Saisissez un nombre entier positif ou nul")
    private Integer nbrResponsableChantier;
}
