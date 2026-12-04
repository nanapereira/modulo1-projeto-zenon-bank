package br.com.zenon.fraud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Finds transactions using an in-memory index keyed by origin customer name.
 */
public class TransactionMapRepository implements TransactionRepository {
    private final Map<String, Transaction> transactionsByOriginCustomer;

    /**
     * Creates an index from origin customer names to their first transactions.
     *
     * @param transactions transactions to index
     */
    public TransactionMapRepository(List<Transaction> transactions) {
        Map<String, Transaction> index = new HashMap<>();
        transactions.forEach(transaction ->
                index.putIfAbsent(transaction.originationCustomer().name(), transaction)
        );
        this.transactionsByOriginCustomer = Map.copyOf(index);
    }

    /**
     * Looks up the first indexed transaction for the specified origin customer.
     *
     * @param customerName origin customer's identifier
     * @return the matching transaction, or an empty optional if none is found
     */
    @Override
    public Optional<Transaction> findTransactionByOriginCustomerName(String customerName) {
        return Optional.ofNullable(transactionsByOriginCustomer.get(customerName));
    }
}
