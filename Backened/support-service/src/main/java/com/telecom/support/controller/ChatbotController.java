package com.telecom.support.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/support/chatbot")
@CrossOrigin("*")
public class ChatbotController {

    @GetMapping
    public ResponseEntity<String> askQuestion(@RequestParam String question) {

        String q = question.toLowerCase();

        if (q.contains("bill")) {
            return ResponseEntity.ok("You can check your bill from the Billing section.");
        } else if (q.contains("plan")) {
            return ResponseEntity.ok("You can view and change plans from the Plan section.");
        } else if (q.contains("payment")) {
            return ResponseEntity.ok("Payments can be made using UPI, debit card, or credit card.");
        } else if (q.contains("password")) {
            return ResponseEntity.ok("You can reset password using your mobile number and security answer.");
        }

        return ResponseEntity.ok("Please raise a support ticket for this query.");
    }
}