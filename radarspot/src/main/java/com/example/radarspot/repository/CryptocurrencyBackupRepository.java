package com.example.radarspot.repository;

import com.example.radarspot.model.CryptocurrencyBackup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CryptocurrencyBackupRepository
        extends JpaRepository<CryptocurrencyBackup, Long>, JpaSpecificationExecutor<CryptocurrencyBackup> {
    List<CryptocurrencyBackup> findByOriginalId(Long originalId);
}
