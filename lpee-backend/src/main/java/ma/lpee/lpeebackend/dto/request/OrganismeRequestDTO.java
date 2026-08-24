package ma.lpee.lpeebackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class OrganismeRequestDTO {
    @NotBlank(message = "Le code organisme est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N}]+(?:-[\\p{L}\\p{N}]+)*)$",
            message = "Le code organisme doit contenir au moins une lettre et uniquement des lettres, chiffres ou tirets"
    )
    private String codeOrganisme;

    @NotBlank(message = "Le nom de l'organisme est obligatoire")
    @Pattern(
            regexp = "^(?:\\s*|(?=.*\\p{L})[\\p{L}\\p{N} '&\u2019.,+()/\\-]+)$",
            message = "Le nom de l'organisme doit contenir au moins une lettre et uniquement des caractères valides"
    )
    private String nomOrganisme;

    @Pattern(
            regexp = "^(?:|/api/organismes/images/[0-9a-fA-F-]+\\.(?:jpg|jpeg|png|webp))$",
            message = "L'image de l'organisme est invalide"
    )
    private String imageOrganisme;

    public void setCodeOrganisme(String codeOrganisme) {
        this.codeOrganisme = codeOrganisme == null ? null : codeOrganisme.trim();
    }

    public void setNomOrganisme(String nomOrganisme) {
        this.nomOrganisme = nomOrganisme == null ? null : nomOrganisme.trim().replaceAll("\\s+", " ");
    }

    public void setImageOrganisme(String imageOrganisme) {
        this.imageOrganisme = imageOrganisme == null ? null : imageOrganisme.trim();
    }
}
