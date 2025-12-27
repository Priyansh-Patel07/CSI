package com.csi.suffix.Service;

import com.csi.suffix.Entity.CFVerification;
import com.csi.suffix.Entity.User;
import com.csi.suffix.Repository.CFVerificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CFVerificationService {

    @Autowired
    private CFVerificationRepository repo;

    public String generateToken() {
        return "CF_" + UUID.randomUUID().toString();
    }

    public void saveToken(User user, String token) {
        CFVerification v = new CFVerification();
        v.setUser(user);
        v.setToken(token);
        repo.save(v);
    }
}
