package com.example.radarspot.repository;

import com.example.radarspot.model.Wallet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long>, JpaSpecificationExecutor<Wallet> {
    List<Wallet> findByUserId(Long userId);

    Page<Wallet> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
