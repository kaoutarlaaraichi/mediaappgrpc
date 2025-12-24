package ma.kaoutar.mediaserver.dao.repositories;

import ma.kaoutar.mediaserver.dao.entities.CreatorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CreatorRepository extends JpaRepository<CreatorEntity, String> {

    // Trouver un créateur par email
    Optional<CreatorEntity> findByEmail(String email);

    // Vérifier si un créateur existe par email
    boolean existsByEmail(String email);
}
