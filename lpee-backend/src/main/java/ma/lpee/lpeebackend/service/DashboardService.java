package ma.lpee.lpeebackend.service;

import lombok.RequiredArgsConstructor;
import ma.lpee.lpeebackend.dto.response.DashboardUniteResponseDTO;
import ma.lpee.lpeebackend.entity.EquipementEssai;
import ma.lpee.lpeebackend.entity.RealisationEssai;
import ma.lpee.lpeebackend.entity.Utilisateur;
import ma.lpee.lpeebackend.repository.EquipementEssaiRepository;
import ma.lpee.lpeebackend.repository.RealisationEssaiRepository;
import ma.lpee.lpeebackend.security.AuthenticatedUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final AuthenticatedUserService authenticatedUserService;
    private final RealisationEssaiRepository realisationEssaiRepository;
    private final EquipementEssaiRepository equipementEssaiRepository;

    @Transactional(readOnly = true)
    public DashboardUniteResponseDTO getAuthenticatedUserUnitStatistics() {
        Utilisateur user = authenticatedUserService.getAuthenticatedUser();
        Long unitId = user.getUnite().getIdUnite();
        if ("ADMIN".equals(user.getRole().getCodeRole())) {
            return new DashboardUniteResponseDTO(unitId, user.getUnite().getNomUnite(), user.getUnite().getCodeUnite(), user.getNomUser(),
                    user.getEmail(), user.getRole().getCodeRole(), 0, 0, 0, 0, Map.of(), Map.of());
        }
        List<RealisationEssai> realisations = realisationEssaiRepository.findDashboardDataByUnite(unitId);

        Map<Long, RealisationEssai> distinctTrials = realisations.stream().collect(Collectors.toMap(
                item -> item.getEssai().getIdEssai(), Function.identity(), (first, ignored) -> first, LinkedHashMap::new));
        Set<Long> productIds = distinctTrials.values().stream()
                .map(item -> item.getEssai().getProduit().getIdProduit()).collect(Collectors.toSet());
        long familyCount = distinctTrials.values().stream()
                .map(item -> item.getEssai().getProduit().getFamilleProduit().getIdFamille()).distinct().count();
        List<EquipementEssai> equipmentLinks = distinctTrials.isEmpty() ? List.of()
                : equipementEssaiRepository.findDashboardDataByEssaiIds(distinctTrials.keySet());

        Map<String, Long> trialsByProduct = distinctTrials.values().stream().collect(Collectors.groupingBy(
                item -> item.getEssai().getProduit().getNomProduit(), LinkedHashMap::new, Collectors.counting()));
        Map<String, Long> usesByEquipment = equipmentLinks.stream().collect(Collectors.groupingBy(
                item -> item.getEquipement().getDesignation(), LinkedHashMap::new, Collectors.counting()));
        long equipmentCount = equipmentLinks.stream()
                .map(item -> item.getEquipement().getIdEquipement()).distinct().count();
        return new DashboardUniteResponseDTO(unitId, user.getUnite().getNomUnite(), user.getUnite().getCodeUnite(), user.getNomUser(),
                user.getEmail(), user.getRole().getCodeRole(), distinctTrials.size(),
                productIds.size(), equipmentCount, familyCount, trialsByProduct, usesByEquipment);
    }
}
