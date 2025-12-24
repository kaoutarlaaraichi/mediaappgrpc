package ma.kaoutar.mediaclient.controller;

import ma.kaoutar.mediaclient.dto.CreatorDto;
import ma.kaoutar.mediaclient.dto.UploadVideoRequestDto;
import ma.kaoutar.mediaclient.dto.VideoDto;
import ma.kaoutar.mediaclient.service.VideoServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoServiceClient videoService;

    /**
     * Endpoint pour uploader une vidéo
     * POST /api/videos
     */
    @PostMapping
    public ResponseEntity<VideoDto> uploadVideo(@RequestBody UploadVideoRequestDto request) {
        try {
            VideoDto videoDto = videoService.uploadVideo(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(videoDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Endpoint pour récupérer une vidéo par ID
     * GET /api/videos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<VideoDto> getVideo(@PathVariable String id) {
        try {
            VideoDto videoDto = videoService.getVideo(id);
            return ResponseEntity.ok(videoDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Endpoint de test simple
     * POST /api/videos/test
     */
    @PostMapping("/test")
    public ResponseEntity<VideoDto> testUpload() {
        // Créer un créateur de test
        CreatorDto creator = new CreatorDto();
        creator.setName("Badr HIRCHOUA");
        creator.setEmail("hirchoua.badr@gmail.com");
        creator.setChannelDescription("Chaîne de développement");

        // Créer une requête de test
        UploadVideoRequestDto request = new UploadVideoRequestDto();
        request.setTitle("gRPC 101 - Introduction");
        request.setDescription("Cours complet sur gRPC et microservices");
        request.setUrl("https://github.com/badrhr/gRPC101");
        request.setDurationSeconds(380);
        request.setCreator(creator);

        VideoDto videoDto = videoService.uploadVideo(request);
        System.out.println("Vidéo uploadée : " + videoDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(videoDto);
    }
}
