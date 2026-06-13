package com.jobportal.backend.service;

import com.jobportal.backend.dto.ApplyJobRequest;
import com.jobportal.backend.entity.Application;
import com.jobportal.backend.repository.ApplicationRepository;
import com.jobportal.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.jobportal.backend.dto.ApplicantResponse;
import java.time.LocalDateTime;
import java.util.*;
import com.jobportal.backend.entity.User;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;

//    public ApplicationService(
//            ApplicationRepository applicationRepositor) {
//
//        this.applicationRepository = applicationRepository;
//    }


    public ApplicationService(
            ApplicationRepository applicationRepository,
            UserRepository userRepository) {

        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }
    public List<ApplicantResponse> getApplicantDetails(Long jobId) {

        List<Application> applications =
                applicationRepository.findByJobId(jobId);

        List<ApplicantResponse> response =
                new ArrayList<>();

        for (Application app : applications) {

            User user =
                    userRepository.findById(
                                    app.getUserId())
                            .orElse(null);

            if (user != null) {

                response.add(
                        new ApplicantResponse(
                                user.getId(),
                                user.getName(),
                                user.getEmail(),
                                app.getStatus()
                        )
                );
            }
        }

        return response;
    }






    public Application applyJob(
            ApplyJobRequest request) {

        Application application =
                new Application();

        if(applicationRepository
                .existsByUserIdAndJobId(
                        request.getUserId(),
                        request.getJobId())) {

            throw new RuntimeException(
                    "Already Applied");
        }

        application.setUserId(
                request.getUserId());

        application.setJobId(
                request.getJobId());

        application.setStatus(
                "APPLIED");

        application.setAppliedAt(
                LocalDateTime.now());

        return applicationRepository.save(
                application);





    }

    public List<Application> getAllApplications() {

        return applicationRepository.findAll();
    }

    public List<Application> getApplicationsByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }
}