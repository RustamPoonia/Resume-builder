package in.rustampoonia.resumebuilderapi.service;

import in.rustampoonia.resumebuilderapi.document.Resume;
import in.rustampoonia.resumebuilderapi.document.User;
import in.rustampoonia.resumebuilderapi.dto.AuthResponse;
import in.rustampoonia.resumebuilderapi.dto.CreateResumeRequest;
import in.rustampoonia.resumebuilderapi.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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

        return resumeRepository.save(newResume);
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

    public List<Resume> getUserResumes(Object principal) {
        AuthResponse response =  authService.getProfile(principal);

        List<Resume> resumes = resumeRepository.findByUserIdOrderByUpdatedAtDesc(response.getId());

        return resumes;
    }

    public Resume getResumeById(Object principal, String resumeId) {
        AuthResponse response =  authService.getProfile(principal);

        Resume existinfResume = resumeRepository.findByUserIdAndId(response.getId(), resumeId).
                                        orElseThrow(() -> new RuntimeException("Resume Not found"));

        return existinfResume;
    }

    public Resume updateResume(String resumeId, Resume updateData, Authentication authentication) {
        AuthResponse response = authService.getProfile(authentication.getPrincipal());

        Resume existingResume = resumeRepository.findByUserIdAndId(response.getId(),resumeId).orElseThrow(() -> new RuntimeException("Resume not found"));

        existingResume.setTitle(updateData.getTitle());
        existingResume.setThumbnailLink(updateData.getThumbnailLink());
        existingResume.setTemplate(updateData.getTemplate());
        existingResume.setProfileInfo(updateData.getProfileInfo());
        existingResume.setContactInfo(updateData.getContactInfo());
        existingResume.setWorkExperience(updateData.getWorkExperience());
        existingResume.setEducation(updateData.getEducation());
        existingResume.setSkills(updateData.getSkills());
        existingResume.setProjects(updateData.getProjects());
        existingResume.setCertifications(updateData.getCertifications());
        existingResume.setLanguage(updateData.getLanguage());
        existingResume.setInterests(updateData.getInterests());

        resumeRepository.save(existingResume);

        return existingResume;
    }

    public void deleteResume(String resumeId, Object principal) {

        AuthResponse response = authService.getProfile(principal);

        Resume existingResume =  resumeRepository.findByUserIdAndId(response.getId(),resumeId)
                        .orElseThrow(() -> new RuntimeException("Resume not found"));

        resumeRepository.delete(existingResume);

    }
}
