package com.csi.suffix.SchedulerConfig;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CfPlatformApplication {
    public static void main(String[] args) {
        SpringApplication.run(CfPlatformApplication.class, args);
    }
}
