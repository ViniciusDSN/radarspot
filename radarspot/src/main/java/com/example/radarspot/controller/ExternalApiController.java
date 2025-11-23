package com.example.radarspot.controller;

import com.example.radarspot.service.ExternalApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/external")
@RequiredArgsConstructor
public class ExternalApiController {

    private final ExternalApiService externalApiService;

    @GetMapping("/prices")
    public ResponseEntity<String> getPrices(@RequestParam String ids,
            @RequestParam(defaultValue = "usd") String vsCurrencies) {
        return ResponseEntity.ok(externalApiService.getCryptoPrice(ids, vsCurrencies));
    }
}
