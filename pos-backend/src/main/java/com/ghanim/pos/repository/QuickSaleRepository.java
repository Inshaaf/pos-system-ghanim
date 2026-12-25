package com.ghanim.pos.repository;

import com.ghanim.pos.entity.QuickSale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface QuickSaleRepository extends JpaRepository<QuickSale, Long> {
    List<QuickSale> findByStatusOrderByCreatedAtDesc(String status);
    List<QuickSale> findByCreatedAtBetweenOrderByCreatedAtDesc(LocalDateTime from, LocalDateTime to);
    List<QuickSale> findByCreatedAtBetweenAndStatusNotOrderByCreatedAtDesc(
            LocalDateTime from, LocalDateTime to, String status);

    long countByCreatedAtBetweenAndStatusNot(LocalDateTime from, LocalDateTime to, String status);

    @Query("""
        SELECT qs.salesperson.id, qs.salesperson.name, COUNT(qs), COALESCE(SUM(qs.total), 0)
        FROM QuickSale qs
        WHERE qs.createdAt BETWEEN :from AND :to AND qs.status <> 'CANCELLED'
          AND qs.salesperson IS NOT NULL
        GROUP BY qs.salesperson.id, qs.salesperson.name
        """)
    List<Object[]> salespersonQuickSalesBetween(@Param("from") LocalDateTime from,
                                                @Param("to") LocalDateTime to);

    @Query("SELECT COALESCE(SUM(qs.total), 0) FROM QuickSale qs WHERE qs.createdAt BETWEEN :from AND :to AND qs.status <> 'CANCELLED'")
    BigDecimal sumTotalBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    @Query("SELECT COALESCE(SUM(qs.total), 0) FROM QuickSale qs WHERE qs.createdAt BETWEEN :from AND :to AND qs.paymentMethod = 'CASH' AND qs.status <> 'CANCELLED'")
    BigDecimal sumCashBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    @Query("SELECT COALESCE(SUM(qs.total), 0) FROM QuickSale qs WHERE qs.createdAt BETWEEN :from AND :to AND qs.paymentMethod IN ('TRANSFER', 'CARD') AND qs.status <> 'CANCELLED'")
    BigDecimal sumTransferBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
}
