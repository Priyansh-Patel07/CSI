package com.csi.suffix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SuffixApplication {

	public static void main(String[] args) {
		SpringApplication.run(SuffixApplication.class, args);
	}

}
