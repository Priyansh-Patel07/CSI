package com.csi.suffix.Contoller;

import com.csi.suffix.Entity.User;
import com.csi.suffix.Repository.UserRepository;
import com.csi.suffix.Service.VerificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cf")
public class CFVerificationController {

    private final VerificationService verificationService;
    private final UserRepository userRepository;

    public CFVerificationController(VerificationService verificationService,
                                    UserRepository userRepository) {
        this.verificationService = verificationService;
        this.userRepository = userRepository;
    }

    @PostMapping("/verify")
    public String verifyCF(
            @RequestParam String cfHandle,
            @RequestParam String token
    ) {
        boolean verified = verificationService.verifyCFHandle(cfHandle, token);

        if (verified) {
            User user = userRepository.findByCfHandle(cfHandle)
                    .orElseThrow();

            user.setVerified(true);
            userRepository.save(user);

            return "✅ CF Handle Verified Successfully!";
        }

        return "❌ Verification Failed!";
    }
}