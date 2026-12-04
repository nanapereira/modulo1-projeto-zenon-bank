package br.com.zenon.fraud;

import java.util.Optional;

/**
 * Defines lookup operations for transactions.
 */
public interface TransactionRepository {
    /**
     * Finds a transaction initiated by the specified customer.
     *
     * @param customerName origin customer's identifier
     * @return a matching transaction, or an empty optional if none is found
     */
    Optional<Transaction> findTransactionByOriginCustomerName(String customerName);
}
