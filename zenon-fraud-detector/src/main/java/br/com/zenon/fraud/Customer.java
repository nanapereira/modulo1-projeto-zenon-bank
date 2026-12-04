package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a customer and their account balances in a transaction.
 *
 * @param name        the customer's identifier
 * @param oldBalance  the account balance before the transaction
 * @param newBalance  the account balance after the transaction
 * @throws NullPointerException     if a required component is null
 * @throws IllegalArgumentException if either balance is negative
 */
public record Customer(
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
