package com.transactionsystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class TransactionHistoryResponse {

    private Long transactionId;
    private Long senderId;
    private String senderUsername;
    private Long receiverId;
    private String receiverUsername;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private String status;

    public TransactionHistoryResponse() {}

    public TransactionHistoryResponse(
        Long transactionId,
        Long senderId,
        String senderUsername,
        Long receiverId,
        String receiverUsername,
        BigDecimal amount,
        LocalDateTime timestamp,
        String status
    ) {
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.senderUsername = senderUsername;
        this.receiverId = receiverId;
        this.receiverUsername = receiverUsername;
        this.amount = amount;
        this.timestamp = timestamp;
        this.status = status;
    }

    public static TransactionHistoryResponseBuilder builder() {
        return new TransactionHistoryResponseBuilder();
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

    public String getSenderUsername() {
        return senderUsername;
    }

    public void setSenderUsername(String senderUsername) {
        this.senderUsername = senderUsername;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public String getReceiverUsername() {
        return receiverUsername;
    }

    public void setReceiverUsername(String receiverUsername) {
        this.receiverUsername = receiverUsername;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public static class TransactionHistoryResponseBuilder {

        private Long transactionId;
        private Long senderId;
        private String senderUsername;
        private Long receiverId;
        private String receiverUsername;
        private BigDecimal amount;
        private LocalDateTime timestamp;
        private String status;

        TransactionHistoryResponseBuilder() {}

        public TransactionHistoryResponseBuilder transactionId(
            Long transactionId
        ) {
            this.transactionId = transactionId;
            return this;
        }

        public TransactionHistoryResponseBuilder senderId(Long senderId) {
            this.senderId = senderId;
            return this;
        }

        public TransactionHistoryResponseBuilder senderUsername(
            String senderUsername
        ) {
            this.senderUsername = senderUsername;
            return this;
        }

        public TransactionHistoryResponseBuilder receiverId(Long receiverId) {
            this.receiverId = receiverId;
            return this;
        }

        public TransactionHistoryResponseBuilder receiverUsername(
            String receiverUsername
        ) {
            this.receiverUsername = receiverUsername;
            return this;
        }

        public TransactionHistoryResponseBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public TransactionHistoryResponseBuilder timestamp(
            LocalDateTime timestamp
        ) {
            this.timestamp = timestamp;
            return this;
        }

        public TransactionHistoryResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        public TransactionHistoryResponse build() {
            return new TransactionHistoryResponse(
                transactionId,
                senderId,
                senderUsername,
                receiverId,
                receiverUsername,
                amount,
                timestamp,
                status
            );
        }
    }
}
