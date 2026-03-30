package com.example.financetrack.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String description;
    private Double amount;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private TimeOfDay timeOfDay;

    public enum TimeOfDay{
        MORNING,AFTERNOON,EVENING,MIDNIGHT;
    }

}
