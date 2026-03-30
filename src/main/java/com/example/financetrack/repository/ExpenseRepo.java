package com.example.financetrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.financetrack.model.expense;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepo extends JpaRepository<expense,Long> {
    List<expense> findByDateBetween(LocalDate startDate,LocalDate endDate);
}
