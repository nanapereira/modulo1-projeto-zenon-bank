package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Produces summary reports for fraudulent transactions.
 */
public class FraudAnalyzer {
    /**
     * Prints fraud counts, largest frauds, suspicious customers, total loss, and counts by type.
     *
     * @param transactions transactions to analyze
     */
    public void analyzeFraud(List<Transaction> transactions) {
        List<Transaction> frauds = transactions.stream()
                .filter(Transaction::isFraud)
                .toList();

        System.out.println("1. Total de Fraudes: " + frauds.size());

        System.out.println("2. Top 3 Fraudes de Maior Valor:");
        getTopFraudTransactions(frauds).forEach(
                transaction -> System.out.println(transaction.amount().toPlainString())
        );

        System.out.println("3. Clientes Suspeitos:");
        getTopSuspiciousCustomers(frauds).forEach(System.out::println);

        System.out.println("4. Prejuízo Total: " + getTotalLoss(frauds).toPlainString());

        System.out.println("5. Fraudes por Tipo:");
        getFraudCountByType(frauds).forEach(
                (type, count) -> System.out.println(" - " + type + ": " + count)
        );
    }

    private List<Transaction> getTopFraudTransactions(List<Transaction> frauds) {
        return frauds.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(3)
                .toList();
    }

    private List<String> getTopSuspiciousCustomers(List<Transaction> frauds) {
        return frauds.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(transaction -> transaction.originationCustomer().name())
                .distinct()
                .limit(5)
                .toList();
    }

    private BigDecimal getTotalLoss(List<Transaction> frauds) {
        return frauds.stream()
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Map<TransactionType, Long> getFraudCountByType(List<Transaction> frauds) {
        return frauds.stream()
                .collect(Collectors.groupingBy(
                        Transaction::type,
                        () -> new EnumMap<>(TransactionType.class),
                        Collectors.counting()
                ));
    }
}
