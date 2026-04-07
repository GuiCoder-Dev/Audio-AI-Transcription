package br.com.guilherme.gui_voice_transcription.controller;

import br.com.guilherme.gui_voice_transcription.service.TranscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("ai")
public class TranscriptionController {

    private final TranscriptionService transcriptionService;

    public TranscriptionController(TranscriptionService transcriptionService) {
        this.transcriptionService = transcriptionService;
    }

    @PostMapping("transcribe")
    @ResponseStatus(value = HttpStatus.OK)
    public ResponseEntity<String> transcribeAudio(@RequestParam("file") MultipartFile file) {
        try {
            String transcripiton = transcriptionService.transcribeAudio(file);
            return ResponseEntity.ok(transcripiton);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing the audio file " + e.getMessage());
        }

    }

}
