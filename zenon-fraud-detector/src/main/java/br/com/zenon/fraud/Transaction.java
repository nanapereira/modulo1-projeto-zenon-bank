package br.com.zenon.fraud;

import java.math.BigDecimal;

/**
 * Represents a financial transaction and its fraud indicators.
 *
 * @param step                 transaction sequence step
 * @param type                 transaction type
 * @param amount               transaction amount
 * @param originationCustomer  customer initiating the transaction
 * @param destinationCustomer customer receiving the transaction
 * @param isFraud              whether the transaction is marked as fraud
 * @param isFlaggedFraud       whether the transaction was flagged by the system
 * @throws IllegalArgumentException if the step is not positive, the type is null,
 *                                  or the amount is negative
 */
public record Transaction(
        int step,
        TransactionType type,
        BigDecimal amount,
        Customer originationCustomer,
        Customer destinationCustomer,
        boolean isFraud,
        boolean isFlaggedFraud
) {
    public Transaction {
        if (step < 1) {
            throw new IllegalArgumentException("Step must be positive");
        }
        if (type == null) {
            throw new IllegalArgumentException("Transaction type must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must be non-negative");
        }
    }

    /**
     * Returns the identifier of the customer who initiated this transaction.
     *
     * @return the origin customer's name
     */
    public String getCustomerName() {
        return originationCustomer.name();
    }
}
