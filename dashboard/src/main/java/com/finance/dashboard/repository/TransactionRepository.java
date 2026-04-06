package com.finance.dashboard.repository;

import com.finance.dashboard.model.Transaction;
import com.finance.dashboard.model.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(TransactionType type);

    List<Transaction> findByCategory(String category);

    List<Transaction> findByDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT COALESCE(SUM(t.amount),0) FROM Transaction t WHERE t.type = 'INCOME'")
    Double getTotalIncome();

    @Query("SELECT COALESCE(SUM(t.amount),0) FROM Transaction t WHERE t.type = 'EXPENSE'")
    Double getTotalExpense();

    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t GROUP BY t.category")
    List<Object[]> getCategoryWiseTotals();

    List<Transaction> findTop5ByOrderByDateDesc();

    @Query("SELECT MONTH(t.date), SUM(t.amount) FROM Transaction t GROUP BY MONTH(t.date)")
    List<Object[]> getMonthlyTrends();

    @Query("""
    SELECT t FROM Transaction t
    WHERE t.isDeleted = false
    AND (:type IS NULL OR t.type = :type)
    AND (:category IS NULL OR t.category = :category)
    AND (:startDate IS NULL OR t.date >= :startDate)
    AND (:endDate IS NULL OR t.date <= :endDate)
    """)
    Page<Transaction> filterTransactions(
            TransactionType type,
            String category,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    Optional<Transaction> findByIdAndIsDeletedFalse(Long id);
}
