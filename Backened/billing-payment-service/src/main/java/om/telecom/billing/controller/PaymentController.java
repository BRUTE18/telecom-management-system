package om.telecom.billing.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import om.telecom.billing.dto.PaymentRequest;
import om.telecom.billing.entity.Transaction;
import om.telecom.billing.repository.TransactionRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PaymentController {

    private final TransactionRepository transactionRepository;

    public PaymentController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @PostMapping("/payments")
    public ResponseEntity<Transaction> makePayment(@RequestBody PaymentRequest request) {

        Transaction transaction = new Transaction();

        transaction.setUserId(request.getUserId());
        transaction.setAmount(request.getAmount());
        transaction.setPlanDetails(request.getPlanDetails());
        transaction.setPaymentMode(request.getPaymentMode());
        transaction.setTransactionStatus("SUCCESS");
        transaction.setTransactionTime(LocalDateTime.now());

        return ResponseEntity.ok(transactionRepository.save(transaction));
    }

    @GetMapping("/transactions/{userId}")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable Long userId) {
        return ResponseEntity.ok(transactionRepository.findByUserId(userId));
    }
}