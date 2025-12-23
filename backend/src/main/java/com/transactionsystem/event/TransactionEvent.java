package com.transactionsystem.event;

import com.transactionsystem.model.Transaction;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Event published after a successful transaction for async audit logging
 * AI-Generated: Event-driven approach to decouple audit from transaction flow
 */
public class TransactionEvent {

    private final Long transactionId;
    private final Long senderId;
    private final Long receiverId;
    private final BigDecimal amount;
    private final Transaction.TransactionStatus status;
    private final BigDecimal senderBalanceBefore;
    private final BigDecimal senderBalanceAfter;
    private final BigDecimal receiverBalanceBefore;
    private final BigDecimal receiverBalanceAfter;

    public TransactionEvent(
        Long transactionId,
        Long senderId,
        Long receiverId,
        BigDecimal amount,
        Transaction.TransactionStatus status,
        BigDecimal senderBalanceBefore,
        BigDecimal senderBalanceAfter,
        BigDecimal receiverBalanceBefore,
        BigDecimal receiverBalanceAfter
    ) {
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
        this.status = status;
        this.senderBalanceBefore = senderBalanceBefore;
        this.senderBalanceAfter = senderBalanceAfter;
        this.receiverBalanceBefore = receiverBalanceBefore;
        this.receiverBalanceAfter = receiverBalanceAfter;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Transaction.TransactionStatus getStatus() {
        return status;
    }

    public BigDecimal getSenderBalanceBefore() {
        return senderBalanceBefore;
    }

    public BigDecimal getSenderBalanceAfter() {
        return senderBalanceAfter;
    }

    public BigDecimal getReceiverBalanceBefore() {
        return receiverBalanceBefore;
    }

    public BigDecimal getReceiverBalanceAfter() {
        return receiverBalanceAfter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransactionEvent that = (TransactionEvent) o;
        return Objects.equals(transactionId, that.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId);
    }
}
