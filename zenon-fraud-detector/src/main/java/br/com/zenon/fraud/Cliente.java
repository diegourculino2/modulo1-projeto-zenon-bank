package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Cliente(
        String name,
        BigDecimal oldBalance,
        BigDecimal newBalance
) {

}
