package br.com.zenon;

import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //extractedTransactions();
        extractedTransactionsBadData();
    }

    private static void extractedTransactions() {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("transactions.csv");

        for (int i = 0; i < 10 && i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }
    }

    private static void extractedTransactionsBadData() {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("paysim_with_bad_data.csv");

        System.out.println(transactions.size());
        transactions.forEach(System.out::println);
    }
}
