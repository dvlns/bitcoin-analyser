package com.example.bitcoin_analyser.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BitcoinPrice {
    private String symbol;
    private double priceUsd;
    private Instant timestamp;
}
