package ma.lpee.lpeebackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@Getter
@AllArgsConstructor
public class DashboardUniteResponseDTO {
    private Long idUnite;
    private String nomUnite;
    private String codeUnite;
    private String nomUser;
    private String email;
    private String role;
    private long nombreEssais;
    private long nombreProduits;
    private long nombreEquipements;
    private long nombreFamilles;
    private Map<String, Long> essaisParProduit;
    private Map<String, Long> utilisationsParEquipement;
}
