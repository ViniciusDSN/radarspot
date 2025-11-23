package com.example.radarspot.controller;

import com.example.radarspot.dto.CryptocurrencyDTO;
import com.example.radarspot.model.CryptocurrencyBackup;
import com.example.radarspot.service.CryptocurrencyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cryptocurrencies")
@RequiredArgsConstructor
public class CryptocurrencyController {

    private final CryptocurrencyService cryptocurrencyService;

    @PostMapping
    public ResponseEntity<CryptocurrencyDTO> create(@Valid @RequestBody CryptocurrencyDTO dto) {
        return new ResponseEntity<>(cryptocurrencyService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CryptocurrencyDTO> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(cryptocurrencyService.getOne(id));
    }

    @GetMapping
    public ResponseEntity<Page<CryptocurrencyDTO>> getAll(Pageable pageable,
            @RequestParam(required = false) String filter) {
        return ResponseEntity.ok(cryptocurrencyService.getAll(pageable, filter));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CryptocurrencyDTO> update(@PathVariable Long id, @Valid @RequestBody CryptocurrencyDTO dto) {
        return ResponseEntity.ok(cryptocurrencyService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cryptocurrencyService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Snapshot endpoints

    @PostMapping("/{id}/snapshot")
    public ResponseEntity<Void> createSnapshot(@PathVariable Long id) {
        cryptocurrencyService.createSnapshot(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/snapshots")
    public ResponseEntity<List<CryptocurrencyBackup>> getSnapshots(@PathVariable Long id) {
        return ResponseEntity.ok(cryptocurrencyService.getSnapshots(id));
    }

    @PostMapping("/restore")
    public ResponseEntity<Void> restoreSnapshot(@RequestParam Long snapshotId) {
        cryptocurrencyService.restoreSnapshot(snapshotId);
        return ResponseEntity.ok().build();
    }
}
