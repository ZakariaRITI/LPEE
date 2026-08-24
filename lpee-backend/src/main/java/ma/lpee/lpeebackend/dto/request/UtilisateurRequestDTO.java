package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UtilisateurRequestDTO {
    @NotNull(message = "L'ID du rôle est obligatoire")
    @Positive(message = "Le rôle sélectionné est invalide")
    private Long idRole;

    @NotNull(message = "L'ID de l'unité est obligatoire")
    @Positive(message = "L'unité sélectionnée est invalide")
    private Long idUnite;

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Pattern(regexp = "^(?:|(?=.*\\p{L})[\\p{L}\\p{N} .'’()\\-]+)$", message = "Le nom d'utilisateur doit contenir un texte valide")
    private String nomUser;

    @NotBlank(message = "Le matricule est obligatoire")
    @Pattern(regexp = "^(?:|[\\p{L}\\p{N}]+(?:[-._/][\\p{L}\\p{N}]+)*)$", message = "Le matricule doit respecter un format valide")
    private String matricule;

    @NotBlank(message = "L'email est obligatoire")
    @Pattern(regexp = "^(?:|(?=.{1,254}$)(?=.{1,64}@)[A-Za-z0-9]+(?:[._%+\\-][A-Za-z0-9]+)*@(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+[A-Za-z]{2,63})$", message = "Format d'email invalide")
    private String email;

    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d]).{8,}$",
            message = "Le mot de passe doit contenir au moins 8 caractères, une majuscule, une minuscule, un chiffre et un caractère spécial"
    )
    private String motDePasse;

    @Pattern(regexp = "^(?:ACTIF|INACTIF)$", message = "Le statut est invalide")
    private String statut;

    public void setNomUser(String nomUser) {
        this.nomUser = nomUser == null ? null : nomUser.trim().replaceAll("\\s+", " ");
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule == null ? null : matricule.trim();
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse == null || motDePasse.isBlank() ? null : motDePasse;
    }
}
