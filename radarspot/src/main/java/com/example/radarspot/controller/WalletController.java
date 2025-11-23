package com.example.radarspot.controller;

import com.example.radarspot.dto.WalletDTO;
import com.example.radarspot.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping
    public ResponseEntity<WalletDTO> create(@Valid @RequestBody WalletDTO dto) {
        return new ResponseEntity<>(walletService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WalletDTO> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(walletService.getOne(id));
    }

    @GetMapping
    public ResponseEntity<Page<WalletDTO>> getAll(Pageable pageable, @RequestParam(required = false) String filter) {
        return ResponseEntity.ok(walletService.getAll(pageable, filter));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WalletDTO> update(@PathVariable Long id, @Valid @RequestBody WalletDTO dto) {
        return ResponseEntity.ok(walletService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        walletService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
