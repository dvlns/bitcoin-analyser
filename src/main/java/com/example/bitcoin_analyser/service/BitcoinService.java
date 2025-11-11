package com.example.bitcoin_analyser.service;

import com.example.bitcoin_analyser.model.BitcoinPrice;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Instant;
import java.util.Map;

@Service
public class BitcoinService {
    private static final String BINANCE_API_URL = "https://api.binance.com/api/v3/ticker/price";

    public BitcoinPrice getCurrentPrice(){
        RestTemplate restTemplate = new RestTemplate();
        String uri = UriComponentsBuilder.fromHttpUrl(BINANCE_API_URL)
                .queryParam("symbol", "BTCUSDT")
                .toUriString();
        Map<String, Object> response = restTemplate.getForObject(uri, Map.class);
        if (response == null || !response.containsKey("price")) {
            throw new RuntimeException("Failed to fetch Bitcoin price from Binance");
        }

        double price = Double.parseDouble((String) response.get("price"));

        return new BitcoinPrice("BTC", price, Instant.now());
    }
}
