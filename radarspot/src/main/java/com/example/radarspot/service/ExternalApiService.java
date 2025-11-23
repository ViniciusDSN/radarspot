package com.example.radarspot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class ExternalApiService {

    private final RestTemplate restTemplate;

    @Value("${api.coingecko.url}")
    private String apiUrl;

    public String getCryptoPrice(String ids, String vsCurrencies) {
        String url = String.format("%s/simple/price?ids=%s&vs_currencies=%s", apiUrl, ids, vsCurrencies);
        return restTemplate.getForObject(url, String.class);
    }
}
