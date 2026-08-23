package ma.lpee.lpeebackend.repository;

import ma.lpee.lpeebackend.entity.EquipementEssai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Collection;

@Repository
public interface EquipementEssaiRepository extends JpaRepository<EquipementEssai, Long> {

    List<EquipementEssai> findByEssaiIdEssai(Long idEssai);

    List<EquipementEssai> findByEquipementIdEquipement(Long idEquipement);

    boolean existsByEssaiIdEssaiAndEquipementIdEquipement(Long idEssai, Long idEquipement);

    @Query("SELECT ee FROM EquipementEssai ee JOIN FETCH ee.equipement WHERE ee.essai.idEssai IN :idsEssais")
    List<EquipementEssai> findDashboardDataByEssaiIds(@Param("idsEssais") Collection<Long> idsEssais);
}
