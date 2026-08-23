package ma.lpee.lpeebackend.repository;

import ma.lpee.lpeebackend.entity.RealisationEssai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface RealisationEssaiRepository extends JpaRepository<RealisationEssai, Long> {

    List<RealisationEssai> findByEssaiIdEssai(Long idEssai);

    List<RealisationEssai> findByUniteIdUnite(Long idUnite);

    @Query("SELECT r FROM RealisationEssai r JOIN FETCH r.essai e JOIN FETCH e.produit p JOIN FETCH p.familleProduit WHERE r.unite.idUnite = :idUnite")
    List<RealisationEssai> findDashboardDataByUnite(@Param("idUnite") Long idUnite);

    List<RealisationEssai> findByCreePar(Long idUser);

    List<RealisationEssai> findByStatut(String statut);
}
