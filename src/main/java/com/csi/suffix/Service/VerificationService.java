package com.csi.suffix.Service;

import com.csi.suffix.Entity.CFVerification;
import com.csi.suffix.Repository.CFVerificationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class VerificationService {

    private final CodeforcesService cfService;
    private final CFVerificationRepository verificationRepo;

    public VerificationService(CodeforcesService cfService,
                               CFVerificationRepository verificationRepo) {
        this.cfService = cfService;
        this.verificationRepo = verificationRepo;
    }

    public boolean verifyCFHandle(String handle, String token) {
        try {
            String response = cfService.getUserSubmissions(handle);

            ObjectMapper mapper = new ObjectMapper();
            var jsonNode = mapper.readTree(response);

            var submissions = jsonNode.get("result");

            for (var submission : submissions) {
                if (submission.has("source")) {
                    String source = submission.get("source").asText();
                    if (source.contains(token)) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}