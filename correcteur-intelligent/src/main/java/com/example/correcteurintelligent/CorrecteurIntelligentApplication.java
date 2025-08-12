package com.example.correcteurintelligent;

import com.example.correcteurintelligent.services.CopyService;
import jakarta.annotation.Resource;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CorrecteurIntelligentApplication implements CommandLineRunner {

    @Resource
    CopyService copyService;

    public static void main(String[] args) {
        SpringApplication.run(CorrecteurIntelligentApplication.class, args);
    }

    @Override
    public void run(String... arg) throws Exception {
        copyService.init();
    }
}
