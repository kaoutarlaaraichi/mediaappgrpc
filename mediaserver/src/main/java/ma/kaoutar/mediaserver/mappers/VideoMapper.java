package ma.kaoutar.mediaserver.mappers;

import ma.kaoutar.lab.UploadVideoRequest;
import ma.kaoutar.lab.Video;
import ma.kaoutar.mediaserver.dao.entities.VideoEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VideoMapper {

    private final ModelMapper modelMapper = new ModelMapper();
    private final CreatorMapper creatorMapper;

    public VideoMapper(CreatorMapper creatorMapper) {
        this.creatorMapper = creatorMapper;
    }

    /**
     * Convertit une VideoEntity en Video Proto
     */
    public Video fromEntityToProto(VideoEntity entity) {
        return Video.newBuilder()
                .setId(entity.getId())
                .setTitle(entity.getTitle())
                .setDescription(entity.getDescription() != null ? entity.getDescription() : "")
                .setUrl(entity.getUrl())
                .setDurationSeconds(entity.getDurationSeconds())
                .setUploadTimestamp(entity.getUploadTimestamp())
                .setCreator(creatorMapper.fromEntityToProto(entity.getCreator()))
                .build();
    }

    /**
     * Convertit un UploadVideoRequest en VideoEntity
     */
    public VideoEntity fromUploadRequestToEntity(UploadVideoRequest request) {
        VideoEntity entity = new VideoEntity();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setUrl(request.getUrl());
        entity.setDurationSeconds(request.getDurationSeconds());
        entity.setUploadTimestamp(System.currentTimeMillis());
        return entity;
    }
}
