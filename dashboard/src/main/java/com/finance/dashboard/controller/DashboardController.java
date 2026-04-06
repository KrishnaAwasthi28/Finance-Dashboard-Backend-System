package com.finance.dashboard.controller;

import com.finance.dashboard.dto.CategoryResponse;
import com.finance.dashboard.dto.DashboardSummaryResponse;
import com.finance.dashboard.dto.TransactionResponse;
import com.finance.dashboard.dto.TrendResponse;
import com.finance.dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryResponse> getSummary() {
        return ResponseEntity.ok(dashboardService.getSummary());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/category-wise")
    public ResponseEntity<List<CategoryResponse>> getCategoryWise() {
        return ResponseEntity.ok(dashboardService.getCategoryWise());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/recent")
    public ResponseEntity<List<TransactionResponse>> getRecent() {
        return ResponseEntity.ok(dashboardService.getRecent());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/trends")
    public ResponseEntity<List<TrendResponse>> getTrends() {
        return ResponseEntity.ok(dashboardService.getTrends());
    }
}
