package br.com.zenon.fraud;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads transaction records from CSV files.
 */
public class TransactionIngestor {
    /**
     * Ingests transactions from a CSV file and returns a list of Transaction objects.
     *
     * @param fileName the name of the CSV file to ingest.
     * @return a list of Transaction objects.
     * @throws UncheckedIOException if the file cannot be read
     */
    public List<Transaction> ingestTransaction(String fileName) {
        return ingestTransaction(fileName, Integer.MAX_VALUE);
    }

    /**
     * Ingests up to the specified number of data rows from a CSV file.
     *
     * @param fileName the name of the CSV file to ingest.
     * @param maxRows  the maximum number of data rows to read, excluding the header.
     * @return a list of successfully parsed transactions.
     * @throws IllegalArgumentException if {@code maxRows} is negative
     * @throws UncheckedIOException      if the file cannot be read
     */
    public List<Transaction> ingestTransaction(String fileName, int maxRows) {
        if (maxRows < 0) {
            throw new IllegalArgumentException("Maximum number of rows must not be negative");
        }

        Path filePath = Path.of("data", fileName);
        List<Transaction> transactions = new ArrayList<>();

        try (var reader = Files.newBufferedReader(filePath)) {
            String line;
            boolean header = true;
            int rowsRead = 0;

            while (rowsRead < maxRows && (line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }

                rowsRead++;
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
        boolean isFraud = parseFlag(fields[9]);
        boolean isFlaggedFraud = parseFlag(fields[10]);

        return new Transaction(
                step,
                type,
                amount,
                originationCustomer,
                destinationCustomer,
                isFraud,
                isFlaggedFraud
        );
    }

    private boolean parseFlag(String field) {
        return switch (field) {
            case "0" -> false;
            case "1" -> true;
            default -> throw new IllegalArgumentException("Fraud flags must be 0 or 1");
        };
    }
}
