package com.example.radarspot.service;

import com.example.radarspot.dto.CryptocurrencyDTO;
import com.example.radarspot.model.Cryptocurrency;
import com.example.radarspot.model.CryptocurrencyBackup;
import com.example.radarspot.model.Wallet;
import com.example.radarspot.repository.CryptocurrencyBackupRepository;
import com.example.radarspot.repository.CryptocurrencyRepository;
import com.example.radarspot.repository.WalletRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CryptocurrencyService implements CrudService<Cryptocurrency, Long, CryptocurrencyDTO> {

    private final CryptocurrencyRepository cryptocurrencyRepository;
    private final CryptocurrencyBackupRepository backupRepository;
    private final WalletRepository walletRepository;

    @Override
    @Transactional
    public CryptocurrencyDTO create(CryptocurrencyDTO dto) {
        Wallet wallet = walletRepository.findById(dto.getWalletId())
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found"));

        Cryptocurrency crypto = Cryptocurrency.builder()
                .symbol(dto.getSymbol())
                .name(dto.getName())
                .amount(dto.getAmount())
                .wallet(wallet)
                .build();
        crypto = cryptocurrencyRepository.save(crypto);
        return mapToDTO(crypto);
    }

    @Override
    public CryptocurrencyDTO getOne(Long id) {
        Cryptocurrency crypto = cryptocurrencyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cryptocurrency not found"));
        return mapToDTO(crypto);
    }

    @Override
    public Page<CryptocurrencyDTO> getAll(Pageable pageable, String filter) {
        if (filter != null && !filter.isEmpty()) {
            return cryptocurrencyRepository
                    .findByNameContainingIgnoreCaseOrSymbolContainingIgnoreCase(filter, filter, pageable)
                    .map(this::mapToDTO);
        }
        return cryptocurrencyRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    @Transactional
    public CryptocurrencyDTO update(Long id, CryptocurrencyDTO dto) {
        Cryptocurrency crypto = cryptocurrencyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cryptocurrency not found"));

        crypto.setSymbol(dto.getSymbol());
        crypto.setName(dto.getName());
        crypto.setAmount(dto.getAmount());

        crypto = cryptocurrencyRepository.save(crypto);
        return mapToDTO(crypto);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        cryptocurrencyRepository.deleteById(id);
    }

    @Transactional
    public void createSnapshot(Long id) {
        Cryptocurrency crypto = cryptocurrencyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cryptocurrency not found"));

        CryptocurrencyBackup backup = CryptocurrencyBackup.builder()
                .originalId(crypto.getId())
                .symbol(crypto.getSymbol())
                .name(crypto.getName())
                .amount(crypto.getAmount())
                .walletId(crypto.getWallet().getId())
                .snapshotDate(LocalDateTime.now())
                .build();

        backupRepository.save(backup);
    }

    public List<CryptocurrencyBackup> getSnapshots(Long originalId) {
        return backupRepository.findByOriginalId(originalId);
    }

    @Transactional
    public void restoreSnapshot(Long snapshotId) {
        CryptocurrencyBackup backup = backupRepository.findById(snapshotId)
                .orElseThrow(() -> new EntityNotFoundException("Snapshot not found"));

        Cryptocurrency crypto = cryptocurrencyRepository.findById(backup.getOriginalId())
                .orElseThrow(() -> new EntityNotFoundException("Original Cryptocurrency not found"));

        crypto.setSymbol(backup.getSymbol());
        crypto.setName(backup.getName());
        crypto.setAmount(backup.getAmount());
        // Wallet restoration might be tricky if wallet was deleted, but assuming wallet
        // exists

        cryptocurrencyRepository.save(crypto);
    }

    private CryptocurrencyDTO mapToDTO(Cryptocurrency crypto) {
        return CryptocurrencyDTO.builder()
                .id(crypto.getId())
                .symbol(crypto.getSymbol())
                .name(crypto.getName())
                .amount(crypto.getAmount())
                .walletId(crypto.getWallet().getId())
                .build();
    }
}
