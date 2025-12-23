package com.transactionsystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class TransferResponse {

    private Long transactionId;
    private Long senderId;
    private Long receiverId;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private String status;
    private BigDecimal senderBalance;
    private BigDecimal receiverBalance;

    public TransferResponse() {}

    public TransferResponse(
        Long transactionId,
        Long senderId,
        Long receiverId,
        BigDecimal amount,
        LocalDateTime timestamp,
        String status,
        BigDecimal senderBalance,
        BigDecimal receiverBalance
    ) {
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.status = status;
        this.senderBalance = senderBalance;
        this.receiverBalance = receiverBalance;
    }

    public static TransferResponseBuilder builder() {
        return new TransferResponseBuilder();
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getSenderBalance() {
        return senderBalance;
    }

    public void setSenderBalance(BigDecimal senderBalance) {
        this.senderBalance = senderBalance;
    }

    public BigDecimal getReceiverBalance() {
        return receiverBalance;
    }

    public void setReceiverBalance(BigDecimal receiverBalance) {
        this.receiverBalance = receiverBalance;
    }

    public static class TransferResponseBuilder {

        private Long transactionId;
        private Long senderId;
        private Long receiverId;
        private BigDecimal amount;
        private LocalDateTime timestamp;
        private String status;
        private BigDecimal senderBalance;
        private BigDecimal receiverBalance;

        TransferResponseBuilder() {}

        public TransferResponseBuilder transactionId(Long transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public TransferResponseBuilder senderId(Long senderId) {
            this.senderId = senderId;
            return this;
        }

        public TransferResponseBuilder receiverId(Long receiverId) {
            this.receiverId = receiverId;
            return this;
        }

        public TransferResponseBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public TransferResponseBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public TransferResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        public TransferResponseBuilder senderBalance(BigDecimal senderBalance) {
            this.senderBalance = senderBalance;
            return this;
        }

        public TransferResponseBuilder receiverBalance(
            BigDecimal receiverBalance
        ) {
            this.receiverBalance = receiverBalance;
            return this;
        }

        public TransferResponse build() {
            return new TransferResponse(
                transactionId,
                senderId,
                receiverId,
                amount,
                timestamp,
                status,
                senderBalance,
                receiverBalance
            );
        }
    }
}
