package in.rustampoonia.resumebuilderapi.controllers;

import in.rustampoonia.resumebuilderapi.document.Resume;
import in.rustampoonia.resumebuilderapi.dto.CreateResumeRequest;
import in.rustampoonia.resumebuilderapi.service.ResumeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static in.rustampoonia.resumebuilderapi.util.AppConstants.*;

@RestController
@RequestMapping(RESUME_CONTROLLER)
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping
    public ResponseEntity<?> createResume(@Valid @RequestBody CreateResumeRequest request,
                                          Authentication authentication){
        Resume newResume = resumeService.createResume(request,authentication.getPrincipal());

        return ResponseEntity.status(HttpStatus.CREATED).body(newResume);
    }

    @GetMapping
    public ResponseEntity<?> getUserResumes(){

    }

    @GetMapping(ID)
    public ResponseEntity<?> getResumeById(@PathVariable String id){

    }

    @PutMapping(ID)
    public ResponseEntity<?> updateResume(@PathVariable String id,
                                          @RequestBody Resume updateData){

    }

    @PutMapping(UPLOAD_IMAGES)
    public ResponseEntity<?> uploadResumeImages(@PathVariable String id,
                                                @RequestPart(value = "thumbnail",required = true)MultipartFile thumbnail,
                                                @RequestPart(value = "profileImage",required = false)MultipartFile profileImage,
                                                HttpServletRequest request){

    }

    @DeleteMapping(ID)
    public ResponseEntity<?> deleteResume(@PathVariable String id){

    }
}
