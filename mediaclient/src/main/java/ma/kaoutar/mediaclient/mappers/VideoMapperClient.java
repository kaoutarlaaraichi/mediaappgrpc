package ma.kaoutar.mediaclient.mappers;

import ma.kaoutar.lab.UploadVideoRequest;
import ma.kaoutar.lab.Video;
import ma.kaoutar.mediaclient.dto.UploadVideoRequestDto;
import ma.kaoutar.mediaclient.dto.VideoDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class VideoMapperClient {

    private final ModelMapper modelMapper = new ModelMapper();

    @Autowired
    private CreatorMapperClient creatorMapper;

    /**
     * Convertit Video Proto en VideoDto
     */
    public VideoDto fromVideoProtoToVideoDto(Video videoProto) {
        VideoDto dto = new VideoDto();
        dto.setId(videoProto.getId());
        dto.setTitle(videoProto.getTitle());
        dto.setDescription(videoProto.getDescription());
        dto.setUrl(videoProto.getUrl());
        dto.setDurationSeconds(videoProto.getDurationSeconds());
        dto.setUploadTimestamp(videoProto.getUploadTimestamp());
        dto.setCreator(creatorMapper.fromCreatorProtoToCreatorDto(videoProto.getCreator()));
        return dto;
    }

    /**
     * Convertit UploadVideoRequestDto en UploadVideoRequest Proto
     */
    public UploadVideoRequest fromDtoToUploadRequestProto(UploadVideoRequestDto dto) {
        return UploadVideoRequest.newBuilder()
                .setTitle(dto.getTitle())
                .setDescription(dto.getDescription() != null ? dto.getDescription() : "")
                .setUrl(dto.getUrl())
                .setDurationSeconds(dto.getDurationSeconds())
                .setCreator(creatorMapper.fromDtoToCreatorProto(dto.getCreator()))
                .build();
    }
}
