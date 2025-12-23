package com.transactionsystem.service;

import com.transactionsystem.dto.TransactionHistoryResponse;
import com.transactionsystem.model.Transaction;
import com.transactionsystem.repository.TransactionRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionHistoryService {

    private final TransactionRepository transactionRepository;

    public TransactionHistoryService(
        TransactionRepository transactionRepository
    ) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional(readOnly = true)
    public List<TransactionHistoryResponse> getUserTransactionHistory(
        Long userId
    ) {
        List<Transaction> transactions = transactionRepository.findByUserId(
            userId
        );

        return transactions
            .stream()
            .map(this::mapToHistoryResponse)
            .collect(Collectors.toList());
    }

    private TransactionHistoryResponse mapToHistoryResponse(
        Transaction transaction
    ) {
        return TransactionHistoryResponse.builder()
            .transactionId(transaction.getId())
            .senderId(transaction.getSender().getId())
            .senderUsername(transaction.getSender().getUsername())
            .receiverId(transaction.getReceiver().getId())
            .receiverUsername(transaction.getReceiver().getUsername())
            .amount(transaction.getAmount())
            .timestamp(transaction.getTimestamp())
            .status(transaction.getStatus().name())
            .build();
    }
}
