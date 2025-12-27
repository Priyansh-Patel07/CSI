package com.csi.suffix.Contoller;

import com.csi.suffix.Entity.User;
import com.csi.suffix.Repository.UserRepository;
import com.csi.suffix.Service.CFVerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cf")
public class CFController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CFVerificationService verificationService;

    @PostMapping("/generate-token")
    public String generateToken(@RequestParam String cfHandle) {

        User user = userRepo.findByCfHandle(cfHandle)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = verificationService.generateToken();
        verificationService.saveToken(user, token);

        return token;
    }
}
