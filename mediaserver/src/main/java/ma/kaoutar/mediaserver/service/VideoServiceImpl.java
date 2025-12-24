package ma.kaoutar.mediaserver.service;

import io.grpc.stub.StreamObserver;
import ma.kaoutar.lab.UploadVideoRequest;
import ma.kaoutar.lab.Video;
import ma.kaoutar.lab.VideoIdRequest;
import ma.kaoutar.lab.VideoServiceGrpc;
import ma.kaoutar.mediaserver.dao.entities.CreatorEntity;
import ma.kaoutar.mediaserver.dao.entities.VideoEntity;
import ma.kaoutar.mediaserver.mappers.CreatorMapper;
import ma.kaoutar.mediaserver.mappers.VideoMapper;
import ma.kaoutar.mediaserver.dao.repositories.CreatorRepository;
import ma.kaoutar.mediaserver.dao.repositories.VideoRepository;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

@GrpcService
public class VideoServiceImpl extends VideoServiceGrpc.VideoServiceImplBase {

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private CreatorRepository creatorRepository;

    @Autowired
    private VideoMapper videoMapper;

    @Autowired
    private CreatorMapper creatorMapper;

    /**
     * Méthode RPC pour uploader une vidéo
     */
    @Override
    public void uploadVideo(UploadVideoRequest request,
                            StreamObserver<Video> responseObserver) {
        try {
            // 1. Gérer le créateur
            CreatorEntity creator;

            // Vérifier si le créateur existe déjà par email
            if (creatorRepository.existsByEmail(request.getCreator().getEmail())) {
                creator = creatorRepository.findByEmail(request.getCreator().getEmail())
                        .orElseThrow();
            } else {
                // Créer un nouveau créateur
                creator = creatorMapper.fromProtoToEntity(request.getCreator());
                creator = creatorRepository.save(creator);
            }

            // 2. Créer la vidéo
            VideoEntity videoEntity = videoMapper.fromUploadRequestToEntity(request);
            videoEntity.setCreator(creator);

            // 3. Sauvegarder en base de données
            videoEntity = videoRepository.save(videoEntity);

            // 4. Convertir en Proto et envoyer la réponse
            Video videoProto = videoMapper.fromEntityToProto(videoEntity);

            responseObserver.onNext(videoProto);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    /**
     * Méthode RPC pour récupérer une vidéo par ID
     */
    @Override
    public void getVideo(VideoIdRequest request,
                         StreamObserver<Video> responseObserver) {
        try {
            VideoEntity videoEntity = videoRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException("Video not found with id: " + request.getId()));

            Video videoProto = videoMapper.fromEntityToProto(videoEntity);

            responseObserver.onNext(videoProto);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}
