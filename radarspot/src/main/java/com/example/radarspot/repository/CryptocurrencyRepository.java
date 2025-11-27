package com.example.radarspot.repository;

import com.example.radarspot.model.Cryptocurrency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CryptocurrencyRepository
        extends JpaRepository<Cryptocurrency, Long>, JpaSpecificationExecutor<Cryptocurrency> {
    List<Cryptocurrency> findByWalletId(Long walletId);

    Page<Cryptocurrency> findByNameContainingIgnoreCaseOrSymbolContainingIgnoreCase(String name, String symbol,
            Pageable pageable);
}
