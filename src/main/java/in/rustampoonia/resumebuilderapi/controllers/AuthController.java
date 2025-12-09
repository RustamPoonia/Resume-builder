package in.rustampoonia.resumebuilderapi.controllers;

import in.rustampoonia.resumebuilderapi.dto.AuthResponse;
import in.rustampoonia.resumebuilderapi.dto.LoginRequest;
import in.rustampoonia.resumebuilderapi.dto.RegisterRequest;
import in.rustampoonia.resumebuilderapi.service.AuthService;
import in.rustampoonia.resumebuilderapi.service.FileUploadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;

import static in.rustampoonia.resumebuilderapi.util.AppConstants.*;

@RestController
@RequestMapping(AUTH_CONTROLLER)
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    private final FileUploadService fileUploadService;

    @PostMapping(REGISTER)
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Inside auth controller - register():{}",request);
        AuthResponse response = authService.register(request);
        log.info("Response from service - register():{}",response);
        log.info("Response from service : {}",response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping(LOGIN)
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request){
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping(VERIFY_EMAIL)
    public ResponseEntity<?> verifyEmail(@RequestParam String token){
        log.info("Inside verify email controller - verify email():{}",token);
        authService.verifyEmail(token);

        return ResponseEntity.status(HttpStatus.OK).body(Map.of("message","Email verified"));
    }
    @PostMapping(UPLOAD_IMAGE)
    public ResponseEntity<?> uploadImage(@RequestPart("image")MultipartFile file) throws IOException {
        log.info("Inside Auth controller - UploadImage()");
        Map<String ,String> response =fileUploadService.uploadSingleImage(file);
        return ResponseEntity.ok(response);
    }

    @PostMapping(RESEND_VERIFICATION_EMAIL)
    public ResponseEntity<?> resendVerificationEmail(@RequestBody Map<String,String> body){
        String email = body.get("email");

        if(Objects.isNull(email)){
            return ResponseEntity.badRequest().body(Map.of("message","Email is required"));
        }

        authService.resendVerificationEmail(email);

        return ResponseEntity.ok(Map.of("success",true,"message","Verification email sent."));
    }

    @GetMapping(PROFILE)
    public ResponseEntity<?> getProfile(Authentication authentication){
        Object principalObject = authentication.getPrincipal();

        AuthResponse currentProfile = authService.getProfile(principalObject);

        return ResponseEntity.ok(currentProfile);
    }

}