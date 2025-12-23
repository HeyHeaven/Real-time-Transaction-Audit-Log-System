package com.transactionsystem.service;

import com.transactionsystem.event.TransactionEvent;
import com.transactionsystem.model.AuditLog;
import com.transactionsystem.repository.AuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * AI-Generated Async Audit Service
 * Uses @Async to decouple audit logging from main transaction flow
 * Ensures audit failures don't rollback successful transactions
 */
@Service
public class AuditService {

    private static final Logger log = LoggerFactory.getLogger(
        AuditService.class
    );

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    /**
     * Asynchronously logs transaction audit
     * AI-Recommendation: REQUIRES_NEW propagation ensures audit has independent transaction
     *
     * @param event Transaction event containing audit details
     */
    @Async
    @EventListener
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logTransaction(TransactionEvent event) {
        try {
            log.info(
                "Creating audit log for transaction: {}",
                event.getTransactionId()
            );

            AuditLog auditLog = AuditLog.builder()
                .transactionId(event.getTransactionId())
                .senderId(event.getSenderId())
                .receiverId(event.getReceiverId())
                .amount(event.getAmount())
                .status(event.getStatus())
                .senderBalanceBefore(event.getSenderBalanceBefore())
                .senderBalanceAfter(event.getSenderBalanceAfter())
                .receiverBalanceBefore(event.getReceiverBalanceBefore())
                .receiverBalanceAfter(event.getReceiverBalanceAfter())
                .build();

            auditLogRepository.save(auditLog);

            log.info(
                "Audit log created successfully: auditId={}",
                auditLog.getId()
            );
        } catch (Exception e) {
            // Log error but don't propagate to avoid affecting main transaction
            log.error(
                "Failed to create audit log for transaction {}: {}",
                event.getTransactionId(),
                e.getMessage(),
                e
            );

            // In production: Send to dead letter queue or alert system
        }
    }
}
