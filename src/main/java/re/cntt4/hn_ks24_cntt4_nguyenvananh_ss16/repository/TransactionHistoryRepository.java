package re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.repository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.entity.TransactionHistory;

import java.util.List;

public interface TransactionHistoryRepository
        extends JpaRepository<TransactionHistory, Long> {

    // 1. Method Query + Paging
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    // 2. Custom Query
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findLargeTransactions(@Param("amount") double amount);
}