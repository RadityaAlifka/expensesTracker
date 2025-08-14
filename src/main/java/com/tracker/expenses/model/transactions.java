package com.tracker.expenses.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table
public class transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private String category;
    private LocalDate date;

}
