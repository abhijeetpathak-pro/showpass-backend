package com.showpass.showpass_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
public class ShowpassApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShowpassApiApplication.class, args);
    }
    
 // OMDb API ko call karne ke liye bean
    @Bean
    public RestTemplate restTemplate() {
    	return new RestTemplate();
    }

    @GetMapping("/test")
    public String directTest() {
        return "ShowPass Server is LIVE!";
    }
}