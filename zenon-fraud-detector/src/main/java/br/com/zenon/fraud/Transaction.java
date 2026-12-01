package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(
        int step,
        TransactionType type,
        BigDecimal amount,
        Customer originationCustomer,
        Customer destinationCustomer,
        boolean isFraud,
        boolean isFlaggedFraud
) {
}
