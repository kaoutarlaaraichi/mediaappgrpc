package ma.kaoutar.mediaserver.mappers;

import ma.kaoutar.lab.Creator;
import ma.kaoutar.mediaserver.dao.entities.CreatorEntity;
import org.springframework.stereotype.Component;

@Component
public class CreatorMapper {

    /**
     * Convertit une CreatorEntity en Creator Proto
     */
    public Creator fromEntityToProto(CreatorEntity entity) {
        return Creator.newBuilder()
                .setId(entity.getId())
                .setName(entity.getName())
                .setEmail(entity.getEmail())
                .setChannelDescription(
                        entity.getChannelDescription() != null ? entity.getChannelDescription() : ""
                )
                .build();
    }

    /**
     * Convertit un Creator Proto en CreatorEntity
     */
    public CreatorEntity fromProtoToEntity(Creator proto) {
        CreatorEntity entity = new CreatorEntity();
        // Ne pas définir l'ID, il sera généré
        entity.setName(proto.getName());
        entity.setEmail(proto.getEmail());
        entity.setChannelDescription(proto.getChannelDescription());
        return entity;
    }
}
