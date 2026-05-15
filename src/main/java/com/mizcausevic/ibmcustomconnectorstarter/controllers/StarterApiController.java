package com.mizcausevic.ibmcustomconnectorstarter.controllers;

import com.mizcausevic.ibmcustomconnectorstarter.services.StarterService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StarterApiController {

    private final StarterService starterService;

    public StarterApiController(StarterService starterService) {
        this.starterService = starterService;
    }

    @GetMapping("/api/dashboard/summary")
    public Object summary() {
        return starterService.summary();
    }

    @GetMapping("/api/connector")
    public Object connector() {
        return starterService.connector();
    }

    @GetMapping("/api/operations")
    public Object operations() {
        return starterService.operations();
    }

    @GetMapping("/api/descriptor")
    public Object descriptor() {
        return starterService.descriptorFields();
    }

    @GetMapping("/api/packaging")
    public Object packaging() {
        return starterService.packagingSteps();
    }

    @GetMapping("/api/review")
    public Object review() {
        return starterService.reviewChecks();
    }

    @GetMapping("/api/assets")
    public Object assets() {
        return starterService.starterAssets();
    }

    @GetMapping("/api/sample")
    public Object sample() {
        return starterService.snapshot();
    }

    @GetMapping("/api/health")
    public Object health() {
        return Map.of("status", "ok", "service", "ibm-custom-connector-starter");
    }
}
