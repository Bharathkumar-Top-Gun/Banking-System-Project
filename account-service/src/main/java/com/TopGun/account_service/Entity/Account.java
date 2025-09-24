package com.TopGun.account_service.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long userId; // Link to User

    @NotNull
    private String accountType; // SAVINGS / CURRENT

    @NotNull
    private Double balance = 0.0;
}
