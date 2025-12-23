package com.transactionsystem.dto;

import java.math.BigDecimal;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserBalanceResponse {

    private Long userId;
    private String username;
    private BigDecimal balance;
}
