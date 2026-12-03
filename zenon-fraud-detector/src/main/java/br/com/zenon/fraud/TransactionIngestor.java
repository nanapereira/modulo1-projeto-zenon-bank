package br.com.zenon.fraud;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class TransactionIngestor {

    /**
     * Ingests transactions from a CSV file and returns a list of Transaction objects.
     *
     * @param fileName the name of the CSV file to ingest.
     *
     * @return a list of Transaction objects.
     */
    public List<Transaction> ingestTransaction(String fileName) {
        Path filePath = Path.of("data", fileName);
        List<Transaction> transactions = new ArrayList<>();

        try (var reader = Files.newBufferedReader(filePath)) {
            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }

                try {
                    transactions.add(parseTransaction(line));
                } catch (RuntimeException e) {
                    System.err.println("Erro: " + line + " | " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        return transactions;
    }

    /**
     * Parses a single CSV line into a Transaction object.
     *
     * @param line the CSV line to parse.
     *
     * @return a Transaction object.
     */
    private Transaction parseTransaction(String line) {
        String[] fields = line.split(",");
        int step = Integer.parseInt(fields[0]);
        TransactionType type = TransactionType.valueOf(fields[1]);
        BigDecimal amount = new BigDecimal(fields[2]);
        Customer originationCustomer = new Customer(
                fields[3],
                new BigDecimal(fields[4]),
                new BigDecimal(fields[5])
        );
        Customer destinationCustomer = new Customer(
                fields[6],
                new BigDecimal(fields[7]),
                new BigDecimal(fields[8])
        );
        boolean isFraud = Boolean.parseBoolean(fields[7]);
        boolean isFlaggedFraud = Boolean.parseBoolean(fields[8]);

        return new Transaction(step, type, amount, originationCustomer, destinationCustomer, isFraud, isFlaggedFraud);
    }

}
