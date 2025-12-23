package com.transactionsystem.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Objects;

public class TransferRequest {

    @NotNull(message = "Receiver ID is required")
    @Positive(message = "Receiver ID must be positive")
    private Long receiverId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    @Digits(integer = 13, fraction = 2, message = "Amount format invalid")
    private BigDecimal amount;

    public TransferRequest() {}

    public TransferRequest(Long receiverId, BigDecimal amount) {
        this.receiverId = receiverId;
        this.amount = amount;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransferRequest that = (TransferRequest) o;
        return (
            Objects.equals(receiverId, that.receiverId) &&
            Objects.equals(amount, that.amount)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(receiverId, amount);
    }

    @Override
    public String toString() {
        return (
            "TransferRequest{" +
            "receiverId=" +
            receiverId +
            ", amount=" +
            amount +
            '}'
        );
    }
}
