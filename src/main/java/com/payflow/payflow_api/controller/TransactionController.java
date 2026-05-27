package com.payflow.payflow_api.controller;

import com.payflow.payflow_api.DTO.CreateTransactionDto;
import com.payflow.payflow_api.entity.Transaction;
import com.payflow.payflow_api.exception.TransactionExpection;
import com.payflow.payflow_api.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transactions")
    public Transaction createTransaction(@RequestBody CreateTransactionDto transactionDto) throws TransactionExpection {
        System.out.println("WITH @RequestBody: " + transactionDto);
        return transactionService.createTransactionService(transactionDto);
    }

    @GetMapping("/transactions")
    public Page<Transaction> fetchAllTheTransaction(
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "asc") String sortDir
    ) throws  TransactionExpection {
        return transactionService.getAllTransactions(pageSize, pageNumber, sortDir);
    }


}
