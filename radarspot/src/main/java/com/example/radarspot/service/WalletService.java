package com.example.radarspot.service;

import com.example.radarspot.dto.WalletDTO;
import com.example.radarspot.model.User;
import com.example.radarspot.model.Wallet;
import com.example.radarspot.repository.UserRepository;
import com.example.radarspot.repository.WalletRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WalletService implements CrudService<Wallet, Long, WalletDTO> {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public WalletDTO create(WalletDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Wallet wallet = Wallet.builder()
                .name(dto.getName())
                .user(user)
                .build();
        wallet = walletRepository.save(wallet);
        return mapToDTO(wallet);
    }

    @Override
    public WalletDTO getOne(Long id) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found"));
        return mapToDTO(wallet);
    }

    @Override
    public Page<WalletDTO> getAll(Pageable pageable, String filter) {
        if (filter != null && !filter.isEmpty()) {
            return walletRepository.findByNameContainingIgnoreCase(filter, pageable).map(this::mapToDTO);
        }
        return walletRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    @Transactional
    public WalletDTO update(Long id, WalletDTO dto) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found"));
        wallet.setName(dto.getName());
        // User update usually not allowed here directly, or requires logic
        wallet = walletRepository.save(wallet);
        return mapToDTO(wallet);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        walletRepository.deleteById(id);
    }

    private WalletDTO mapToDTO(Wallet wallet) {
        return WalletDTO.builder()
                .id(wallet.getId())
                .name(wallet.getName())
                .userId(wallet.getUser().getId())
                .build();
    }
}
