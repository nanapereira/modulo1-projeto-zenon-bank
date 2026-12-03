package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record Customer (
        String name,
        BigDecimal oldBalance,
        BigDecimal newBalance
) {
    public Customer {
        Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(oldBalance, "oldBalance must not be null");
        Objects.requireNonNull(newBalance, "newBalance must not be null");
        if (oldBalance.signum() < 0) {
            throw new IllegalArgumentException("oldBalance must not be negative");
        }
        if (newBalance.signum() < 0) {
            throw new IllegalArgumentException("newBalance must not be negative");
        }
    }
}
