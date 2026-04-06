package com.finance.dashboard.dto;

import com.drew.lang.annotations.NotNull;
import com.finance.dashboard.model.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TransactionRequest {

    @NotNull
    @Positive
    private Double amount;

    @NotNull
    private TransactionType type;

    @NotBlank
    private String category;

    @NotNull
    private LocalDate date;

    private String description;
}
