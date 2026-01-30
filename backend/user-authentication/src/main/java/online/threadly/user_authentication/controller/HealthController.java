package online.threadly.user_authentication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/health")//checks the status of service:if service is down or not
public class HealthController {
    @GetMapping
    public ResponseEntity<String> healthCheck(){
        return ResponseEntity.ok("User Authentication is running successfully");//allows null value
    }

}
