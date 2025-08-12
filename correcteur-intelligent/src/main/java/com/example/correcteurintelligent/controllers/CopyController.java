package com.example.correcteurintelligent.controllers;

import com.example.correcteurintelligent.domain.Answer;
import com.example.correcteurintelligent.services.CopyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
@PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_MODERATOR') or hasRole('ROLE_ADMIN')")
public class CopyController {

    @Autowired
    private CopyService copyService;

    @PostMapping("/copies/upload")
    public ResponseEntity<String> uploadCopy(@RequestParam("file") MultipartFile file, @RequestParam("examId") Long examId) {
        try {
            copyService.saveCopy(file, examId);
            return ResponseEntity.ok("Uploaded the file successfully: " + file.getOriginalFilename());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body("Could not upload the file: " + file.getOriginalFilename() + "!");
        }
    }

    @GetMapping("/questions/{id}/answers")
    public ResponseEntity<List<Answer>> getAnswersForQuestion(@PathVariable Long id) {
        try {
            List<Answer> answers = copyService.getAnswersForQuestion(id);
            if (answers.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(answers);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/answers/{id}")
    public ResponseEntity<Answer> updateAnswer(@PathVariable Long id, @RequestBody Answer answerDetails) {
        // This is a simplified update. A real implementation would be more robust.
        // It assumes the answer object with the given id exists.
        answerDetails.setId(id);
        Answer updatedAnswer = copyService.saveAnswer(answerDetails);
        return ResponseEntity.ok(updatedAnswer);
    }
}
