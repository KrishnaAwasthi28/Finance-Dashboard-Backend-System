package com.finance.dashboard.service;

import com.finance.dashboard.dto.CategoryResponse;
import com.finance.dashboard.dto.DashboardSummaryResponse;
import com.finance.dashboard.dto.TransactionResponse;
import com.finance.dashboard.dto.TrendResponse;
import com.finance.dashboard.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public DashboardSummaryResponse getSummary() {

        Double income = transactionRepository.getTotalIncome();
        Double expense = transactionRepository.getTotalExpense();

        return DashboardSummaryResponse.builder()
                .totalIncome(income)
                .totalExpense(expense)
                .balance(income - expense)
                .build();
    }

    public List<CategoryResponse> getCategoryWise() {

        return transactionRepository.getCategoryWiseTotals()
                .stream()
                .map(obj -> new CategoryResponse(
                        (String) obj[0],
                        (Double) obj[1]
                ))
                .toList();
    }

    public List<TransactionResponse> getRecent() {

        return transactionRepository.findTop5ByOrderByDateDesc()
                .stream()
                .map(t -> TransactionResponse.builder()
                        .id(t.getId())
                        .amount(t.getAmount())
                        .type(t.getType())
                        .category(t.getCategory())
                        .date(t.getDate())
                        .description(t.getDescription())
                        .userId(t.getCreatedBy().getId())
                        .build())
                .toList();
    }

    public List<TrendResponse> getTrends() {

        return transactionRepository.getMonthlyTrends()
                .stream()
                .map(obj -> new TrendResponse(
                        (Integer) obj[0],
                        (Double) obj[1]
                ))
                .toList();
    }
}
