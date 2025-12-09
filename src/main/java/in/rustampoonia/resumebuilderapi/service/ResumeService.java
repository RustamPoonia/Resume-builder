package in.rustampoonia.resumebuilderapi.service;

import in.rustampoonia.resumebuilderapi.document.Resume;
import in.rustampoonia.resumebuilderapi.dto.AuthResponse;
import in.rustampoonia.resumebuilderapi.dto.CreateResumeRequest;
import in.rustampoonia.resumebuilderapi.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeService {

    private final ResumeRepository resumeRepository;

    private final AuthService authService;

    public Resume createResume(CreateResumeRequest request , Object principalObject) {
        Resume newResume = new Resume();

        AuthResponse response = authService.getProfile(principalObject);

        newResume.setUserId(response.getId());
        newResume.setTitle(request.getTitle());

        setDefaultResumeData(newResume);

    }

    private void setDefaultResumeData(Resume newResume) {
        newResume.setProfileInfo(new Resume.ProfileInfo());
        newResume.setContactInfo(new Resume.ContactInfo());
        newResume.setWorkExperience(new ArrayList<>());
        newResume.setEducation(new ArrayList<>());
        newResume.setSkills(new ArrayList<>());
        newResume.setProjects(new ArrayList<>());
        newResume.setCertifications(new ArrayList<>());
        newResume.setLanguage(new ArrayList<>());
        newResume.setInterests(new ArrayList<>());
    }
}
