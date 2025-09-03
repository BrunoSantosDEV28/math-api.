package com.example.mathapi.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class MathService {
    public BigDecimal add(BigDecimal a, BigDecimal b) { return a.add(b); }
    public BigDecimal sub(BigDecimal a, BigDecimal b) { return a.subtract(b); }
    public BigDecimal mul(BigDecimal a, BigDecimal b) { return a.multiply(b); }
    public BigDecimal div(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0)
            throw new IllegalArgumentException("Divisão por zero");
        return a.divide(b, 16, RoundingMode.HALF_UP);
    }
    public BigDecimal pow(BigDecimal a, BigDecimal b) {
        return a.pow(b.intValueExact());
    }
}
