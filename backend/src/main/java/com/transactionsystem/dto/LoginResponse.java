package com.transactionsystem.dto;

import java.math.BigDecimal;
import java.util.Objects;

public class LoginResponse {

    private String token;
    private Long userId;
    private String username;
    private BigDecimal balance;

    public LoginResponse() {}

    public LoginResponse(
        String token,
        Long userId,
        String username,
        BigDecimal balance
    ) {
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.balance = balance;
    }

    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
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
        LoginResponse that = (LoginResponse) o;
        return (
            Objects.equals(token, that.token) &&
            Objects.equals(userId, that.userId) &&
            Objects.equals(username, that.username) &&
            Objects.equals(balance, that.balance)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(token, userId, username, balance);
    }

    @Override
    public String toString() {
        return (
            "LoginResponse{" +
            "token='" +
            token +
            "'" +
            ", userId=" +
            userId +
            ", username='" +
            username +
            "'" +
            ", balance=" +
            balance +
            '}'
        );
    }

    public static class LoginResponseBuilder {

        private String token;
        private Long userId;
        private String username;
        private BigDecimal balance;

        LoginResponseBuilder() {}

        public LoginResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public LoginResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public LoginResponseBuilder username(String username) {
            this.username = username;
            return this;
        }

        public LoginResponseBuilder balance(BigDecimal balance) {
            this.balance = balance;
            return this;
        }

        public LoginResponse build() {
            return new LoginResponse(token, userId, username, balance);
        }

        public String toString() {
            return (
                "LoginResponse.LoginResponseBuilder(token=" +
                this.token +
                ", userId=" +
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
