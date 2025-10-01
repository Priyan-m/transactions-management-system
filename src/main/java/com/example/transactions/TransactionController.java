package com.example.transactions;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private TransactionService transactionService;
    public TransactionController(TransactionService transactionService)
    {
        this.transactionService = transactionService;
    }
    @GetMapping()
    public List<Transaction> getAllTransaction(){
        return transactionService.getAllTransactions();
    }
    @PostMapping()
    public Transaction saveTransaction(@RequestBody Transaction transaction) {
        return transactionService.saveTransaction(transaction);
    }

}
