package br.com.zenon;

import br.com.zenon.fraud.*;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        Cliente origin1 = new Cliente("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"));
        Cliente dest1 = new Cliente("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0"));
        Transaction t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"), origin1, dest1, false, false);

        Cliente origin2 = new Cliente("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
        Cliente dest2 = new Cliente("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));
        Transaction t2 = new Transaction(743, TransactionType.CASH_OUT, new BigDecimal("850002.52"), origin2, dest2, true, false);

        IO.println(t1);
        IO.println(t2);
    }

}
