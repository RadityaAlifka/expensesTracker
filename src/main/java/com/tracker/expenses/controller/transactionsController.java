package com.tracker.expenses.controller;
import com.tracker.expenses.model.transactions;
import com.tracker.expenses.repository.transactionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class transactionsController {

    @Autowired
    private transactionsRepository transactionsRepository;

    @GetMapping
    public List<transactions> findAll() {
        return transactionsRepository.findAll();
    }
    @PostMapping
    public transactions save(@RequestBody transactions transactions) {
        return transactionsRepository.save(transactions);
    }

}
