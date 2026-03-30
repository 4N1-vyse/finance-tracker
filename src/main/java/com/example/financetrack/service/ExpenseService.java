package com.example.financetrack.service;
import java.time.YearMonth;
import com.example.financetrack.model.expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.financetrack.repository.ExpenseRepo;

import java.time.LocalDate;
import java.util.List;


@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepo expenserepo;
    public Double CalculateForMonth(int year,int month) {
        YearMonth targetMonth = YearMonth.of(year, month);
        LocalDate StartOfMonth = targetMonth.atDay(1);
        LocalDate EndOfMonth = targetMonth.atEndOfMonth();
        List<expense> expensesIn2026 = expenserepo.findByDateBetween(StartOfMonth, EndOfMonth);
        Double total = 0.0;
        for (expense expense : expensesIn2026) {
            total = total + expense.getAmount();
        }

        return total;
    }
        public double CalculateForYear(int year1){
            LocalDate StartOfYear = LocalDate.of(year1,1,1);
            LocalDate EndOfYear = LocalDate.of(year1,12,31);
            List<expense>expensesYearly=expenserepo.findByDateBetween(StartOfYear,EndOfYear);
            Double totalYear= 0.0;
            for(expense expense:expensesYearly){
                totalYear=totalYear+expense.getAmount();
            }
            return totalYear;
        }


}
