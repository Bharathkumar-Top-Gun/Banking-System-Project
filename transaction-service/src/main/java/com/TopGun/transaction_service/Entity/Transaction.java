package com.TopGun.transaction_service.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transactions")
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long fromAccountId; // source account

    private Long toAccountId;   // target account (null for deposit/withdraw)

    @NotNull
    private Double amount;

    private String type; // DEPOSIT / WITHDRAW / TRANSFER

    private LocalDateTime timestamp = LocalDateTime.now();
    
}
