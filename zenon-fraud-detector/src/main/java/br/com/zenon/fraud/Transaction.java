package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(
        int step,
        TransactionType type,
        BigDecimal amount,
        Cliente origin,
        Cliente destination,
        boolean isFraud,
        boolean isFlaggedFraud
) {

}
