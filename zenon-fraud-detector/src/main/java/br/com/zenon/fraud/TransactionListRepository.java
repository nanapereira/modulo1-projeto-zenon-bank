package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;

/**
 * Finds transactions by scanning an in-memory list.
 */
public class TransactionListRepository implements TransactionRepository {
    private final List<Transaction> transactions;

    /**
     * Creates a repository backed by a snapshot of the provided transactions.
     *
     * @param transactions transactions to search
     */
    public TransactionListRepository(List<Transaction> transactions) {
        this.transactions = List.copyOf(transactions);
    }

    /**
     * Finds the first transaction initiated by the specified customer.
     *
     * @param customerName origin customer's identifier
     * @return the first matching transaction, or an empty optional if none is found
     */
    @Override
    public Optional<Transaction> findTransactionByOriginCustomerName(String customerName) {
        return transactions.stream()
                .filter(transaction -> transaction.originationCustomer().name().equals(customerName))
                .findFirst();
    }
}
