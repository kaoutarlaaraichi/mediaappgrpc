package ma.kaoutar.mediaserver.service;

import io.grpc.stub.StreamObserver;
import ma.kaoutar.lab.*;
import ma.kaoutar.mediaserver.dao.entities.CreatorEntity;
import ma.kaoutar.mediaserver.dao.entities.VideoEntity;
import ma.kaoutar.mediaserver.mappers.CreatorMapper;
import ma.kaoutar.mediaserver.mappers.VideoMapper;
import ma.kaoutar.mediaserver.dao.repositories.CreatorRepository;
import ma.kaoutar.mediaserver.dao.repositories.VideoRepository;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@GrpcService
public class CreatorServiceImpl extends CreatorServiceGrpc.CreatorServiceImplBase {

    @Autowired
    private CreatorRepository creatorRepository;

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private CreatorMapper creatorMapper;

    @Autowired
    private VideoMapper videoMapper;

    /**
     * Récupérer un créateur par son ID
     */
    @Override
    public void getCreator(CreatorIdRequest request,
                           StreamObserver<Creator> responseObserver) {
        try {
            CreatorEntity creatorEntity = creatorRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException("Creator not found with id: " + request.getId()));

            Creator creatorProto = creatorMapper.fromEntityToProto(creatorEntity);

            responseObserver.onNext(creatorProto);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    /**
     * Récupérer toutes les vidéos d'un créateur
     */
    @Override
    public void getCreatorVideos(CreatorIdRequest request,
                                 StreamObserver<VideoStream> responseObserver) {
        try {
            // Récupérer toutes les vidéos du créateur
            List<VideoEntity> videoEntities = videoRepository.findByCreatorId(request.getId());

            // Convertir en Proto
            List<Video> videoProtos = videoEntities.stream()
                    .map(videoMapper::fromEntityToProto)
                    .collect(Collectors.toList());

            // Créer le VideoStream
            VideoStream videoStream = VideoStream.newBuilder()
                    .addAllVideos(videoProtos)
                    .build();

            responseObserver.onNext(videoStream);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}
