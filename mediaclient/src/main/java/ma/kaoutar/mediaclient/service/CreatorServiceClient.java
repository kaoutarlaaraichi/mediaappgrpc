package ma.kaoutar.mediaclient.service;

import ma.kaoutar.lab.Creator;
import ma.kaoutar.lab.CreatorIdRequest;
import ma.kaoutar.lab.CreatorServiceGrpc;
import ma.kaoutar.lab.VideoStream;
import ma.kaoutar.mediaclient.dto.CreatorDto;
import ma.kaoutar.mediaclient.dto.VideoDto;
import ma.kaoutar.mediaclient.dto.VideoStreamDto;
import ma.kaoutar.mediaclient.mappers.CreatorMapperClient;
import ma.kaoutar.mediaclient.mappers.VideoMapperClient;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreatorServiceClient {

    @GrpcClient("mediaserver")
    private CreatorServiceGrpc.CreatorServiceBlockingStub creatorServiceStub;

    @Autowired
    private CreatorMapperClient creatorMapper;

    @Autowired
    private VideoMapperClient videoMapper;

    /**
     * Récupère un créateur par ID
     */
    public CreatorDto getCreator(String creatorId) {
        CreatorIdRequest request = CreatorIdRequest.newBuilder()
                .setId(creatorId)
                .build();

        Creator creatorProto = creatorServiceStub.getCreator(request);

        return creatorMapper.fromCreatorProtoToCreatorDto(creatorProto);
    }

    /**
     * Récupère toutes les vidéos d'un créateur
     */
    public VideoStreamDto getCreatorVideos(String creatorId) {
        CreatorIdRequest request = CreatorIdRequest.newBuilder()
                .setId(creatorId)
                .build();

        VideoStream videoStreamProto = creatorServiceStub.getCreatorVideos(request);

        // Convertir la liste de vidéos Proto en DTOs
        List<VideoDto> videoDtos = videoStreamProto.getVideosList().stream()
                .map(videoMapper::fromVideoProtoToVideoDto)
                .collect(Collectors.toList());

        VideoStreamDto streamDto = new VideoStreamDto();
        streamDto.setVideos(videoDtos);

        return streamDto;
    }
}
