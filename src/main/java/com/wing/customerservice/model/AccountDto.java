package com.wing.customerservice.model;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {
    private Long id;
    private Long customerId;
    private String accountTypeName;
    private String currency;
    private BigDecimal balance;
    private BigDecimal availableBalance;
    private LocalDate openDate;
}