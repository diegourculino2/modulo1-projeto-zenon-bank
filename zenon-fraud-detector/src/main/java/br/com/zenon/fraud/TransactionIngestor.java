package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TransactionIngestor {

    public List<Transaction> read(String filename) {

        Path path = Path.of(filename);

        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream()
                 .skip(1)
                 .limit(1000)
                 .map(this::parseTransaction)
                 .toList();

        }catch (Exception e) {
            throw new RuntimeException(e);
        }

        /* OLD MY CODE
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(path.toFile()));
            String line = bufferedReader.readLine();
            int counter = 0;
            while ((line = bufferedReader.readLine()) != null && counter < 10) {
                String[] fields = line.split(",");
                int step = Integer.parseInt(fields[0]);
                TransactionType type = TransactionType.valueOf(fields[1].toUpperCase());
                BigDecimal amount = new BigDecimal(fields[2]);
                Cliente origin = new Cliente(fields[3], new BigDecimal(fields[4]), new BigDecimal(fields[5]));
                Cliente destination = new Cliente(fields[6], new BigDecimal(fields[7]), new BigDecimal(fields[8]));
                boolean isFraud = "1".equals(fields[9]);
                boolean isFlaggedFraud = "1".equals(fields[10]);

                Transaction transaction = new Transaction(step, type, amount, origin, destination, isFraud, isFlaggedFraud);

                listaTransacoes.add(transaction);
                counter++;
            }
            bufferedReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }*/

    }

    private Transaction parseTransaction(String line){

        String[] fields = line.split(",");
        int step = Integer.parseInt(fields[0]);
        TransactionType type = TransactionType.valueOf(fields[1].toUpperCase());
        BigDecimal amount = new BigDecimal(fields[2]);
        Cliente origin = new Cliente(fields[3], new BigDecimal(fields[4]), new BigDecimal(fields[5]));
        Cliente destination = new Cliente(fields[6], new BigDecimal(fields[7]), new BigDecimal(fields[8]));
        boolean isFraud = "1".equals(fields[9]);
        boolean isFlaggedFraud = "1".equals(fields[10]);

        return new Transaction(step, type, amount, origin, destination, isFraud, isFlaggedFraud);
    }
}
