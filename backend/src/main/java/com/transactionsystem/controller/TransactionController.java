package com.transactionsystem.controller;

import com.transactionsystem.dto.TransactionHistoryResponse;
import com.transactionsystem.dto.TransferRequest;
import com.transactionsystem.dto.TransferResponse;
import com.transactionsystem.dto.UserBalanceResponse;
import com.transactionsystem.service.TransactionHistoryService;
import com.transactionsystem.service.TransactionService;
import com.transactionsystem.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TransactionController {

    private final TransactionService transactionService;
    private final TransactionHistoryService historyService;
    private final UserService userService;

    public TransactionController(
        TransactionService transactionService,
        TransactionHistoryService historyService,
        UserService userService
    ) {
        this.transactionService = transactionService;
        this.historyService = historyService;
        this.userService = userService;
    }

    /**
     * Transfer funds between users
     * JWT required - sender ID extracted from token
     */
    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(
        @Valid @RequestBody TransferRequest request,
        Authentication authentication
    ) {
        Long senderId = (Long) authentication.getPrincipal();
        TransferResponse response = transactionService.transferFunds(
            senderId,
            request
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Get transaction history for a user
     * JWT required - validates user can only access own history
     */
    @GetMapping("/transactions/{userId}")
    public ResponseEntity<
        List<TransactionHistoryResponse>
    > getTransactionHistory(
        @PathVariable Long userId,
        Authentication authentication
    ) {
        Long authenticatedUserId = (Long) authentication.getPrincipal();

        // Users can only view their own transaction history
        if (!authenticatedUserId.equals(userId)) {
            return ResponseEntity.status(403).build();
        }

        List<TransactionHistoryResponse> history =
            historyService.getUserTransactionHistory(userId);
        return ResponseEntity.ok(history);
    }

    /**
     * Get user balance
     */
    @GetMapping("/users/{userId}/balance")
    public ResponseEntity<UserBalanceResponse> getUserBalance(
        @PathVariable Long userId,
        Authentication authentication
    ) {
        Long authenticatedUserId = (Long) authentication.getPrincipal();

        // Users can only view their own balance
        if (!authenticatedUserId.equals(userId)) {
            return ResponseEntity.status(403).build();
        }

        UserBalanceResponse balance = userService.getUserBalance(userId);
        return ResponseEntity.ok(balance);
    }
}
