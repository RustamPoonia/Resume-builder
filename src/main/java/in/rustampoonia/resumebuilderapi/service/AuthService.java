package in.rustampoonia.resumebuilderapi.service;

import in.rustampoonia.resumebuilderapi.document.User;
import in.rustampoonia.resumebuilderapi.dto.AuthResponse;
import in.rustampoonia.resumebuilderapi.dto.LoginRequest;
import in.rustampoonia.resumebuilderapi.dto.RegisterRequest;
import in.rustampoonia.resumebuilderapi.exception.ResourceExistsException;
import in.rustampoonia.resumebuilderapi.repository.UserRepository;
import in.rustampoonia.resumebuilderapi.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;

    private final EmailService emailService;

    private final JwtUtil jwtUtil;

    private final BCryptPasswordEncoder passwordEncoder;

    @Value("${app.base.url:http://localhost:8080}")
    private String appBaseUrl;

    public AuthResponse register(RegisterRequest request){
        log.info("Inside AuthService: register() {}" ,request);

        if(userRepository.existsByEmail(request.getEmail())){
            throw new ResourceExistsException("User already exist with this email");
        }

        User newUser = toDocument(request);

        userRepository.save(newUser);
//        Sending verification email
        sendVerificationEmail(newUser);

        return toResponse(newUser);

    }

    private void sendVerificationEmail(User newUser){
        log.info("Inside AuthService - sendVerificationEmail(): {}",newUser);
        try{
            String link = appBaseUrl+"/api/auth/verify-email?token="+newUser.getVerificationToken();
            String html ="<div style='font-family:sans-serif'>" +
                    "<h2>Verify your email</h2>" +
                    "<p>Hi " + newUser.getName() + ", please confirm your email to activate your account.</p>" +

                    "<p>" +
                    "<a href='" + link + "'" +
                    " style='display:inline-block;padding:10px 16px;background:#6366f1;color:#fff;text-decoration:none;border-radius:4px;'>" +
                    "Verify Email" +
                    "</a>" +
                    "</p>" +
                    "<p>Or copy this link: " + link + "</p>" +
                    "<p>This link expires in 24 hours.</p>" +
                    "</div>";
            emailService.sendHtmlEmail(newUser.getEmail(),"Verify your email",html);
        }
        catch(Exception e){
            log.info("Exception occured at sendVerificationEmail():{}",e.getMessage());
           throw new RuntimeException("Failed to send verification email."+ e.getMessage());
        }
    }

    private User toDocument(RegisterRequest request){
      return User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .profileImageUrl(request.getProfileImageUrl())
                .emailVerified(false)
                .subscriptionPlan("Basic")
                .verificationToken(UUID.randomUUID().toString())
                .verificationExpires(LocalDateTime.now().plusHours(24))
                .build();
    }

    private AuthResponse toResponse(User newUser){
        return AuthResponse.builder()
                .id(newUser.getId())
                .name(newUser.getName())
                .email(newUser.getEmail())
                .profileImageUrl(newUser.getProfileImageUrl())
                .emailVerified(newUser.isEmailVerified())
                .subscriptionPlan(newUser.getSubscriptionPlan())
                .createdAt(newUser.getCreatedAt())
                .updatedAt(newUser.getUpdatedAt())
                .build();
    }

    public void verifyEmail(String token){

        User user = userRepository.findByVerificationToken(token)
                        .orElseThrow(() -> new RuntimeException("Invalid or expired verification token"));
        if(user.getVerificationToken() != null && user.getVerificationExpires().isBefore(LocalDateTime.now())){
            throw new RuntimeException("Verification token has expired. Please request new one.");
        }

        user.setEmailVerified(true);
        user.setVerificationExpires(null);
        user.setVerificationToken(null);

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request){
        User existingUser =userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new UsernameNotFoundException("Invalid email or Password"));

        if(!passwordEncoder.matches(request.getPassword(), existingUser.getPassword())){
                throw new UsernameNotFoundException("Invalid email or Password");
        }

        if(!existingUser.isEmailVerified()){
            throw new  RuntimeException("Please verify your email before login");
        }

        String jwt = jwtUtil.generateToken(existingUser.getId());
        AuthResponse  response=toResponse(existingUser);
        response.setToken(jwt);

        return response;
    }

    public void resendVerificationEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        if(user.isEmailVerified()){
            throw new RuntimeException("Email already verified");
        }

        user.setVerificationToken(UUID.randomUUID().toString());
        user.setVerificationExpires(LocalDateTime.now().plusHours(24));

        userRepository.save(user);

        sendVerificationEmail(user);

    }

    public AuthResponse getProfile(Object principalObject) {
        User existingUser = (User) principalObject;
        return toResponse(existingUser);
    }
}
