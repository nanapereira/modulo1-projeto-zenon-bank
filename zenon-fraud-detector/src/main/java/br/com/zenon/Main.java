package br.com.zenon;

import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingestTransaction("transactions.csv");

        for (int i = 0; i < 10 && i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }
    }
}
