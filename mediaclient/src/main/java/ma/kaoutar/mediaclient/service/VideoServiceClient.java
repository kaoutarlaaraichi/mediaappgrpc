package ma.kaoutar.mediaclient.service;

import ma.kaoutar.lab.UploadVideoRequest;
import ma.kaoutar.lab.Video;
import ma.kaoutar.lab.VideoIdRequest;
import ma.kaoutar.lab.VideoServiceGrpc;
import ma.kaoutar.mediaclient.dto.UploadVideoRequestDto;
import ma.kaoutar.mediaclient.dto.VideoDto;
import ma.kaoutar.mediaclient.mappers.VideoMapperClient;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VideoServiceClient {

    /**
     * Injection du stub gRPC
     */
    @GrpcClient("mediaserver")
    private VideoServiceGrpc.VideoServiceBlockingStub videoServiceStub;

    @Autowired
    private VideoMapperClient videoMapper;

    /**
     * Upload une vidéo via gRPC
     */
    public VideoDto uploadVideo(UploadVideoRequestDto requestDto) {
        // Convertir DTO en Proto Request
        UploadVideoRequest protoRequest = videoMapper.fromDtoToUploadRequestProto(requestDto);

        // Appel gRPC synchrone (blocking)
        Video videoProto = videoServiceStub.uploadVideo(protoRequest);

        // Convertir Proto Response en DTO
        return videoMapper.fromVideoProtoToVideoDto(videoProto);
    }

    /**
     * Récupère une vidéo par ID via gRPC
     */
    public VideoDto getVideo(String videoId) {
        VideoIdRequest request = VideoIdRequest.newBuilder()
                .setId(videoId)
                .build();

        Video videoProto = videoServiceStub.getVideo(request);

        return videoMapper.fromVideoProtoToVideoDto(videoProto);
    }
}