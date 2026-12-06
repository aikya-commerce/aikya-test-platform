package com.aikya.testplatform;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test/hello")
    public Map<String, String> hello() {
        return Map.of(
                "service", "AIKYA-TEST-SERVICE",
                "message", "Hello from the AIKYA test service!",
                "status", "UP"
        );
    }
}
