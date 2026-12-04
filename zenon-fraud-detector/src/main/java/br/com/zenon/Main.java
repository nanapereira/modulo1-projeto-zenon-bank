package br.com.zenon;

import br.com.zenon.fraud.FraudAnalyzer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;
import br.com.zenon.fraud.TransactionListRepository;
import br.com.zenon.fraud.TransactionMapRepository;
import br.com.zenon.fraud.TransactionRepository;

import java.util.List;
import java.util.Optional;

/**
 * Application entry point for transaction ingestion and fraud analysis examples.
 */
public class Main {
    /**
     * Runs the transaction ingestion, fraud analysis, and repository search examples.
     *
     * @param args command-line arguments (currently unused)
     */
    public static void main(String[] args) {
        extractedTransactions();
        extractedTransactionsBadData();
        analyzeFraud();
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("transactions.csv");
        testTransactionSearch(
                transactions,
                new TransactionListRepository(transactions)
        );

        List<Transaction> benchmarkTransactions = transactions.subList(0, 100_000);
        benchmarkTransactionSearch(benchmarkTransactions);
    }

    private static void extractedTransactions() {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("transactions.csv", 10);

        transactions.forEach(System.out::println);
    }

    private static void extractedTransactionsBadData() {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("paysim_with_bad_data.csv");

        System.out.println(transactions.size());
        transactions.forEach(System.out::println);
    }

    private static void analyzeFraud() {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("transactions.csv", 50_000);

        FraudAnalyzer analyzer = new FraudAnalyzer();
        analyzer.analyzeFraud(transactions);
    }

    private static void testTransactionSearch(
            List<Transaction> transactions,
            TransactionRepository repository
    ) {
        printTransactionSearchResult(
                "C1231006815",
                repository.findTransactionByOriginCustomerName("C1231006815")
        );
        printTransactionSearchResult(
                "C12345",
                repository.findTransactionByOriginCustomerName("C12345")
        );
    }

    private static void benchmarkTransactionSearch(List<Transaction> transactions) {
        Transaction lastTransaction = transactions.get(transactions.size() - 1);
        String customerName = lastTransaction.originationCustomer().name();

        TransactionRepository listRepository = new TransactionListRepository(transactions);
        long startTime = System.nanoTime();
        Optional<Transaction> listResult =
                listRepository.findTransactionByOriginCustomerName(customerName);
        long listSearchTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        TransactionRepository mapRepository = new TransactionMapRepository(transactions);
        long mapIndexBuildTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        Optional<Transaction> mapResult =
                mapRepository.findTransactionByOriginCustomerName(customerName);
        long mapSearchTime = System.nanoTime() - startTime;

        System.out.println("Busca linear pelo cliente " + customerName + ":");
        printTransactionSearchResult(customerName, listResult);
        System.out.println("Tempo de busca na lista: " + listSearchTime + " ns");

        System.out.println("Busca indexada pelo cliente " + customerName + ":");
        printTransactionSearchResult(customerName, mapResult);
        System.out.println("Tempo para montar o índice Map: " + mapIndexBuildTime + " ns");
        System.out.println("Tempo de busca no Map: " + mapSearchTime + " ns");
    }

    private static void printTransactionSearchResult(
            String customerName,
            Optional<Transaction> result
    ) {
        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Transação não encontrada para o cliente " + customerName)
        );
    }
}
