package com.example.radarspot.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cryptocurrencies_backup")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CryptocurrencyBackup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_id")
    private Long originalId;

    private String symbol;

    private String name;

    private BigDecimal amount;

    @Column(name = "wallet_id")
    private Long walletId;

    @Column(name = "snapshot_date")
    private LocalDateTime snapshotDate;
}
