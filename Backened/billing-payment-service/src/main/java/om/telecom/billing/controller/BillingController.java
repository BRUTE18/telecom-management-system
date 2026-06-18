package om.telecom.billing.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import om.telecom.billing.entity.Bill;
import om.telecom.billing.repository.BillRepository;

@RestController
@RequestMapping("/api/billing")
@CrossOrigin("*")
public class BillingController {

    private final BillRepository billRepository;

    public BillingController(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @PostMapping
    public ResponseEntity<Bill> createBill(@RequestBody Bill bill) {
        return ResponseEntity.ok(billRepository.save(bill));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Bill>> getBills(@PathVariable Long userId) {
        return ResponseEntity.ok(billRepository.findByUserId(userId));
    }

    @GetMapping("/statement/{userId}")
    public ResponseEntity<String> downloadStatement(@PathVariable Long userId) {
        return ResponseEntity.ok("Statement downloaded successfully for user " + userId);
    }
}