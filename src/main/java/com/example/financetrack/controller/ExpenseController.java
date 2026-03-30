package com.example.financetrack.controller;

import com.example.financetrack.model.expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.financetrack.repository.ExpenseRepo;
import com.example.financetrack.service.ExpenseService;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    @Autowired
    private ExpenseRepo expenseRepo;
    @Autowired
    private ExpenseService expenseService;


    @PostMapping
    public expense addExpense(@RequestBody expense newExpense) {

        return expenseRepo.save(newExpense);
    }

    @GetMapping("/total/{year}/{month}")
    public Double getMonthlyTotal(@PathVariable int year, @PathVariable int month){
        return expenseService.CalculateForMonth(year, month);
    }
    @GetMapping("/total/{year}")
    public Double getYearlyTotal(@PathVariable int year1){
        return expenseService.CalculateForYear(year1);
    }
    @GetMapping("/all-items")
    public List<expense>getAllItems(){
        return expenseRepo.findAll();
        }
    }

