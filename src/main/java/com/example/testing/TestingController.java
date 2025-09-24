package com.example.testing;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestingController {

    TestingApplication app = new TestingApplication();

    // Example: /add?a=2&b=3
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return app.add(a, b);
    }

    // Example: /multiply?a=2&b=3
    @GetMapping("/multiply")
    public int multiply(@RequestParam int a, @RequestParam int b) {
        return app.multiply(a, b);
    }
}
