package com.transactionsystem.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(
    name = "audit_logs",
    indexes = {
        @Index(name = "idx_audit_transaction", columnList = "transaction_id"),
        @Index(name = "idx_audit_timestamp", columnList = "timestamp"),
    }
)
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_id", nullable = false)
    private Long transactionId;

    @Column(name = "sender_id", nullable = false)
    private Long senderId;

    @Column(name = "receiver_id", nullable = false)
    private Long receiverId;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Transaction.TransactionStatus status;

    @Column(name = "sender_balance_before", precision = 15, scale = 2)
    private BigDecimal senderBalanceBefore;

    @Column(name = "sender_balance_after", precision = 15, scale = 2)
    private BigDecimal senderBalanceAfter;

    @Column(name = "receiver_balance_before", precision = 15, scale = 2)
    private BigDecimal receiverBalanceBefore;

    @Column(name = "receiver_balance_after", precision = 15, scale = 2)
    private BigDecimal receiverBalanceAfter;

    public AuditLog() {}

    public AuditLog(
        Long id,
        Long transactionId,
        Long senderId,
        Long receiverId,
        BigDecimal amount,
        LocalDateTime timestamp,
        Transaction.TransactionStatus status,
        BigDecimal senderBalanceBefore,
        BigDecimal senderBalanceAfter,
        BigDecimal receiverBalanceBefore,
        BigDecimal receiverBalanceAfter
    ) {
        this.id = id;
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
        this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
        this.status = status;
        this.senderBalanceBefore = senderBalanceBefore;
        this.senderBalanceAfter = senderBalanceAfter;
        this.receiverBalanceBefore = receiverBalanceBefore;
        this.receiverBalanceAfter = receiverBalanceAfter;
    }

    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }

    public static AuditLogBuilder builder() {
        return new AuditLogBuilder();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Transaction.TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(Transaction.TransactionStatus status) {
        this.status = status;
    }

    public BigDecimal getSenderBalanceBefore() {
        return senderBalanceBefore;
    }

    public void setSenderBalanceBefore(BigDecimal senderBalanceBefore) {
        this.senderBalanceBefore = senderBalanceBefore;
    }

    public BigDecimal getSenderBalanceAfter() {
        return senderBalanceAfter;
    }

    public void setSenderBalanceAfter(BigDecimal senderBalanceAfter) {
        this.senderBalanceAfter = senderBalanceAfter;
    }

    public BigDecimal getReceiverBalanceBefore() {
        return receiverBalanceBefore;
    }

    public void setReceiverBalanceBefore(BigDecimal receiverBalanceBefore) {
        this.receiverBalanceBefore = receiverBalanceBefore;
    }

    public BigDecimal getReceiverBalanceAfter() {
        return receiverBalanceAfter;
    }

    public void setReceiverBalanceAfter(BigDecimal receiverBalanceAfter) {
        this.receiverBalanceAfter = receiverBalanceAfter;
    }

    public static class AuditLogBuilder {

        private Long id;
        private Long transactionId;
        private Long senderId;
        private Long receiverId;
        private BigDecimal amount;
        private LocalDateTime timestamp = LocalDateTime.now();
        private Transaction.TransactionStatus status;
        private BigDecimal senderBalanceBefore;
        private BigDecimal senderBalanceAfter;
        private BigDecimal receiverBalanceBefore;
        private BigDecimal receiverBalanceAfter;

        AuditLogBuilder() {}

        public AuditLogBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public AuditLogBuilder transactionId(Long transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public AuditLogBuilder senderId(Long senderId) {
            this.senderId = senderId;
            return this;
        }

        public AuditLogBuilder receiverId(Long receiverId) {
            this.receiverId = receiverId;
            return this;
        }

        public AuditLogBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public AuditLogBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public AuditLogBuilder status(Transaction.TransactionStatus status) {
            this.status = status;
            return this;
        }

        public AuditLogBuilder senderBalanceBefore(
            BigDecimal senderBalanceBefore
        ) {
            this.senderBalanceBefore = senderBalanceBefore;
            return this;
        }

        public AuditLogBuilder senderBalanceAfter(
            BigDecimal senderBalanceAfter
        ) {
            this.senderBalanceAfter = senderBalanceAfter;
            return this;
        }

        public AuditLogBuilder receiverBalanceBefore(
            BigDecimal receiverBalanceBefore
        ) {
            this.receiverBalanceBefore = receiverBalanceBefore;
            return this;
        }

        public AuditLogBuilder receiverBalanceAfter(
            BigDecimal receiverBalanceAfter
        ) {
            this.receiverBalanceAfter = receiverBalanceAfter;
            return this;
        }

        public AuditLog build() {
            return new AuditLog(
                id,
                transactionId,
                senderId,
                receiverId,
                amount,
                timestamp,
                status,
                senderBalanceBefore,
                senderBalanceAfter,
                receiverBalanceBefore,
                receiverBalanceAfter
            );
        }
    }
}
