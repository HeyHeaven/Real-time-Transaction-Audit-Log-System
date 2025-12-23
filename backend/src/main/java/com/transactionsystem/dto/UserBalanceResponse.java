package com.transactionsystem.dto;

import java.math.BigDecimal;
import java.util.Objects;

public class UserBalanceResponse {

    private Long userId;
    private String username;
    private BigDecimal balance;

    public UserBalanceResponse() {}

    public UserBalanceResponse(
        Long userId,
        String username,
        BigDecimal balance
    ) {
        this.userId = userId;
        this.username = username;
        this.balance = balance;
    }

    public static UserBalanceResponseBuilder builder() {
        return new UserBalanceResponseBuilder();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserBalanceResponse that = (UserBalanceResponse) o;
        return (
            Objects.equals(userId, that.userId) &&
            Objects.equals(username, that.username) &&
            Objects.equals(balance, that.balance)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, username, balance);
    }

    @Override
    public String toString() {
        return (
            "UserBalanceResponse{" +
            "userId=" +
            userId +
            ", username='" +
            username +
            "'" +
            ", balance=" +
            balance +
            '}'
        );
    }

    public static class UserBalanceResponseBuilder {

        private Long userId;
        private String username;
        private BigDecimal balance;

        UserBalanceResponseBuilder() {}

        public UserBalanceResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public UserBalanceResponseBuilder username(String username) {
            this.username = username;
            return this;
        }

        public UserBalanceResponseBuilder balance(BigDecimal balance) {
            this.balance = balance;
            return this;
        }

        public UserBalanceResponse build() {
            return new UserBalanceResponse(userId, username, balance);
        }

        public String toString() {
            return (
                "UserBalanceResponse.UserBalanceResponseBuilder(userId=" +
                this.userId +
                ", username=" +
                this.username +
                ", balance=" +
                this.balance +
                ")"
            );
        }
    }
}
