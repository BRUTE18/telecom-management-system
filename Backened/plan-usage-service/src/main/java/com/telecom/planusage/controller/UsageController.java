package com.telecom.planusage.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.telecom.planusage.entity.Usage;
import com.telecom.planusage.repository.UsageRepository;

@RestController
@RequestMapping("/api/usage")
//@CrossOrigin("*")
public class UsageController {

    private final UsageRepository usageRepository;

    public UsageController(UsageRepository usageRepository) {
        this.usageRepository = usageRepository;
    }

    @PostMapping
    public ResponseEntity<Usage> addUsage(@RequestBody Usage usage) {
        return ResponseEntity.ok(usageRepository.save(usage));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Usage>> getUsageByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(usageRepository.findByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usage> updateUsage(@PathVariable Long id, @RequestBody Usage usageRequest) {
        Usage usage = usageRepository.findById(id).orElse(null);

        if (usage == null) {
            return ResponseEntity.notFound().build();
        }

        usage.setUserId(usageRequest.getUserId());
        usage.setDataUsed(usageRequest.getDataUsed());
        usage.setSmsUsed(usageRequest.getSmsUsed());
        usage.setVoiceMinutes(usageRequest.getVoiceMinutes());
        usage.setRemainingData(usageRequest.getRemainingData());
        usage.setRemainingSms(usageRequest.getRemainingSms());
        usage.setRemainingTalktime(usageRequest.getRemainingTalktime());

        return ResponseEntity.ok(usageRepository.save(usage));
    }
}