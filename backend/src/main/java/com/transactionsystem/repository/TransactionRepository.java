package com.transactionsystem.repository;

import com.transactionsystem.model.Transaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository
    extends JpaRepository<Transaction, Long> {
    @Query(
        "SELECT t FROM Transaction t " +
            "WHERE t.sender.id = :userId OR t.receiver.id = :userId " +
            "ORDER BY t.timestamp DESC"
    )
    List<Transaction> findByUserId(Long userId);

    @Query(
        "SELECT t FROM Transaction t " +
            "WHERE t.sender.id = :userId " +
            "ORDER BY t.timestamp DESC"
    )
    List<Transaction> findBySenderId(Long userId);

    @Query(
        "SELECT t FROM Transaction t " +
            "WHERE t.receiver.id = :userId " +
            "ORDER BY t.timestamp DESC"
    )
    List<Transaction> findByReceiverId(Long userId);
}
