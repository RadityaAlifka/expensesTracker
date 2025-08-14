package com.tracker.expenses.repository;

import com.tracker.expenses.model.transactions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface transactionsRepository extends JpaRepository<transactions, Long> {

}
