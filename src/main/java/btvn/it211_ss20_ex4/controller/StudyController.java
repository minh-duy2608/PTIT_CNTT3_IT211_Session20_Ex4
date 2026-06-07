package btvn.it211_ss20_ex4.controller;

import btvn.it211_ss20_ex4.dto.*;
import btvn.it211_ss20_ex4.service.StudyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/elearning/study")
@RequiredArgsConstructor
public class StudyController {

    private final StudyService studyService;

    @GetMapping("/my-progress")
    public ResponseEntity<ProgressDTO> getMyProgress() {
        return ResponseEntity.ok(studyService.getMyProgress());
    }

    @PostMapping("/{courseId}/claim-certificate")
    public ResponseEntity<CertificateResponse> claimCertificate(@PathVariable Long courseId) {
        return ResponseEntity.ok(studyService.claimCertificate(courseId));
    }
}