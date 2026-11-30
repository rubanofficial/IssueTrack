package com.issuetrack.issuetrack.controller;

import com.issuetrack.issuetrack.model.Issue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Issue checkHealth() {
        return new Issue(
                1L,
                "Login button not working",
                "Clicking login does nothing on mobile",
                "OPEN",
                "HIGH");
    }
}