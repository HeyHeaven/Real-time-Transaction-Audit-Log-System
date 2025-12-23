package com.transactionsystem.repository;

import com.transactionsystem.model.AuditLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByTransactionId(Long transactionId);
    List<AuditLog> findBySenderIdOrReceiverId(Long senderId, Long receiverId);
}
