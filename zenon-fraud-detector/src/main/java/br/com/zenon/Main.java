package br.com.zenon;

import br.com.zenon.fraud.FraudAnalyzer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //extractedTransactions();
        //extractedTransactionsBadData();
        analyzeFraud();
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
}
