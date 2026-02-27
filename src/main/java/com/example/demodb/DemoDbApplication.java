package com.example.demodb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoDbApplication {

    private static String version = "1.0";

    public static void main(String[] args) {
        if (args.length > 0) {
            version = args[0];
        }
        SpringApplication.run(DemoDbApplication.class, args);
    }

    @GetMapping("/")
    public String getVersion() {
        return "Version: " + version;
    }
}
