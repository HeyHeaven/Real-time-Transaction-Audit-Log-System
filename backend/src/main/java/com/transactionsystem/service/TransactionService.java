package com.transactionsystem.service;

import com.transactionsystem.dto.TransferRequest;
import com.transactionsystem.dto.TransferResponse;
import com.transactionsystem.event.TransactionEvent;
import com.transactionsystem.exception.*;
import com.transactionsystem.model.Transaction;
import com.transactionsystem.model.User;
import com.transactionsystem.repository.TransactionRepository;
import com.transactionsystem.repository.UserRepository;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

/**
 * AI-Generated Transaction Service with @Transactional for ACID properties
 * Implements pessimistic locking to prevent race conditions
 */
@Service
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(
        TransactionService.class
    );

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final ApplicationEventPublisher eventPublisher;

    public TransactionService(
        UserRepository userRepository,
        TransactionRepository transactionRepository,
        ApplicationEventPublisher eventPublisher
    ) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * Transfer funds between users with full ACID guarantees
     * AI-Generated: Uses ISOLATION_READ_COMMITTED to prevent dirty reads
     * while maintaining reasonable concurrency
     *
     * @param senderId ID of sender
     * @param request Transfer details
     * @return Transfer response with updated balances
     * @throws UserNotFoundException if sender or receiver not found
     * @throws InsufficientBalanceException if sender has insufficient funds
     * @throws InvalidTransferException if transfer is invalid
     */
    @Transactional(
        isolation = Isolation.READ_COMMITTED,
        rollbackFor = Exception.class
    )
    public TransferResponse transferFunds(
        Long senderId,
        TransferRequest request
    ) {
        log.info(
            "Initiating transfer: sender={}, receiver={}, amount={}",
            senderId,
            request.getReceiverId(),
            request.getAmount()
        );

        // Validation: Same sender and receiver
        if (senderId.equals(request.getReceiverId())) {
            throw new InvalidTransferException("Cannot transfer to yourself");
        }

        // Validation: Amount must be positive
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransferException(
                "Transfer amount must be positive"
            );
        }

        // Fetch users with pessimistic lock (AI-recommended for balance updates)
        User sender = userRepository
            .findByIdWithLock(senderId)
            .orElseThrow(() ->
                new UserNotFoundException(
                    "Sender not found with ID: " + senderId
                )
            );

        User receiver = userRepository
            .findByIdWithLock(request.getReceiverId())
            .orElseThrow(() ->
                new UserNotFoundException(
                    "Receiver not found with ID: " + request.getReceiverId()
                )
            );

        // Capture balances before transaction
        BigDecimal senderBalanceBefore = sender.getBalance();
        BigDecimal receiverBalanceBefore = receiver.getBalance();

        // Validate sufficient balance
        if (sender.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                String.format(
                    "Insufficient balance. Current: %.2f, Required: %.2f",
                    sender.getBalance(),
                    request.getAmount()
                )
            );
        }

        // Perform atomic debit and credit
        sender.debit(request.getAmount());
        receiver.credit(request.getAmount());

        // Persist balance changes
        userRepository.save(sender);
        userRepository.save(receiver);

        // Create transaction record
        Transaction transaction = Transaction.builder()
            .sender(sender)
            .receiver(receiver)
            .amount(request.getAmount())
            .status(Transaction.TransactionStatus.SUCCESS)
            .build();

        transaction = transactionRepository.save(transaction);

        log.info("Transfer successful: transactionId={}", transaction.getId());

        // Publish event for async audit logging (AI-recommended decoupling)
        TransactionEvent event = new TransactionEvent(
            transaction.getId(),
            senderId,
            request.getReceiverId(),
            request.getAmount(),
            Transaction.TransactionStatus.SUCCESS,
            senderBalanceBefore,
            sender.getBalance(),
            receiverBalanceBefore,
            receiver.getBalance()
        );

        eventPublisher.publishEvent(event);

        // Build response
        return TransferResponse.builder()
            .transactionId(transaction.getId())
            .senderId(senderId)
            .receiverId(request.getReceiverId())
            .amount(request.getAmount())
            .timestamp(transaction.getTimestamp())
            .status(transaction.getStatus().name())
            .senderBalance(sender.getBalance())
            .receiverBalance(receiver.getBalance())
            .build();
    }
}
