package ma.kaoutar.mediaserver.dao.repositories;

import ma.kaoutar.mediaserver.dao.entities.VideoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<VideoEntity, String> {

    // Méthode pour trouver toutes les vidéos d'un créateur
    List<VideoEntity> findByCreatorId(String creatorId);

    // Méthode pour rechercher par titre (optionnel)
    List<VideoEntity> findByTitleContainingIgnoreCase(String title);
}
