package ma.kaoutar.mediaclient.controller;

import ma.kaoutar.mediaclient.dto.CreatorDto;
import ma.kaoutar.mediaclient.dto.VideoStreamDto;
import ma.kaoutar.mediaclient.service.CreatorServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/creators")
public class CreatorController {

    @Autowired
    private CreatorServiceClient creatorService;

    /**
     * Récupérer un créateur par ID
     * GET /api/creators/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<CreatorDto> getCreator(@PathVariable String id) {
        try {
            CreatorDto creatorDto = creatorService.getCreator(id);
            return ResponseEntity.ok(creatorDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Récupérer toutes les vidéos d'un créateur
     * GET /api/creators/{id}/videos
     */
    @GetMapping("/{id}/videos")
    public ResponseEntity<VideoStreamDto> getCreatorVideos(@PathVariable String id) {
        try {
            VideoStreamDto videoStream = creatorService.getCreatorVideos(id);
            return ResponseEntity.ok(videoStream);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
