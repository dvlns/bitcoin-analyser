package com.example.bitcoin_analyser.controller;

import com.example.bitcoin_analyser.model.BitcoinPrice;
import com.example.bitcoin_analyser.service.BitcoinService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/btc")
public class BitcoinController {
    private final BitcoinService bitcoinService;

    public BitcoinController(BitcoinService bitcoinService) {
        this.bitcoinService = bitcoinService;
    }

    @GetMapping("/price")
    public BitcoinPrice getBitcoinPrice() {
        return bitcoinService.getCurrentPrice();
    }
}
