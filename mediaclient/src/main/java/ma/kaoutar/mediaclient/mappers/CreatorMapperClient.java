package ma.kaoutar.mediaclient.mappers;

import ma.kaoutar.lab.Creator;
import ma.kaoutar.mediaclient.dto.CreatorDto;
import org.springframework.stereotype.Component;

@Component
public class CreatorMapperClient {

    /**
     * Convertit Creator Proto en CreatorDto
     */
    public CreatorDto fromCreatorProtoToCreatorDto(Creator creatorProto) {
        CreatorDto dto = new CreatorDto();
        dto.setId(creatorProto.getId());
        dto.setName(creatorProto.getName());
        dto.setEmail(creatorProto.getEmail());
        dto.setChannelDescription(creatorProto.getChannelDescription());
        return dto;
    }

    /**
     * Convertit CreatorDto en Creator Proto
     */
    public Creator fromDtoToCreatorProto(CreatorDto dto) {
        return Creator.newBuilder()
                .setName(dto.getName())
                .setEmail(dto.getEmail())
                .setChannelDescription(dto.getChannelDescription() != null ? dto.getChannelDescription() : "")
                .build();
    }
}
