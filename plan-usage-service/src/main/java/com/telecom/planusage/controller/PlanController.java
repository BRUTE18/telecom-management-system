package com.telecom.planusage.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.telecom.planusage.entity.Plan;
import com.telecom.planusage.repository.PlanRepository;

@RestController
@RequestMapping("/api/plans")
//@CrossOrigin("*")
public class PlanController {

    private final PlanRepository planRepository;

    public PlanController(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @PostMapping
    public ResponseEntity<Plan> addPlan(@RequestBody Plan plan) {
        return ResponseEntity.ok(planRepository.save(plan));
    }

    @GetMapping
    public ResponseEntity<List<Plan>> getAllPlans() {
        return ResponseEntity.ok(planRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plan> getPlan(@PathVariable Long id) {
        return ResponseEntity.ok(planRepository.findById(id).orElse(null));
    }

    @PutMapping("/change/{userId}/{planId}")
    public ResponseEntity<String> changePlan(@PathVariable Long userId, @PathVariable Long planId) {
        return ResponseEntity.ok("Plan changed successfully for user " + userId);
    }
}