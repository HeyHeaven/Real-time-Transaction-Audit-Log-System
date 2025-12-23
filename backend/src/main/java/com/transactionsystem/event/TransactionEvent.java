package com.transactionsystem.event;

import com.transactionsystem.model.Transaction;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Event published after a successful transaction for async audit logging
 * AI-Generated: Event-driven approach to decouple audit from transaction flow
 */
@Data
@AllArgsConstructor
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
}
