import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;

public class GoldencasesRunner {
    public static void main(String[] args) throws Exception {
        Path csvPath = Path.of("torodo-java-development-task-2/starter/data/golden_cases.csv");
        if (!Files.exists(csvPath)) {
            csvPath = Path.of("starter/data/golden_cases.csv");
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        int acceptedCount = 0;

        System.out.println("=== ACCEPTED DELIVERIES (20 ROWS) ===");

        try (BufferedReader br = new BufferedReader(new FileReader(csvPath.toFile()))) {
            String header = br.readLine();
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] cols = line.split(",", 11);

                String caseId = cols[0].trim();
                String litresStr = cols[3].trim();
                String expectedStatus = cols[7].trim();
                String expectedRateStr = cols[8].trim();
                String expectedAmountStr = cols[9].trim();

                if ("ACCEPTED".equalsIgnoreCase(expectedStatus)) {
                    acceptedCount++;

                    BigDecimal litres = new BigDecimal(litresStr).setScale(1, RoundingMode.HALF_UP);
                    BigDecimal rate = new BigDecimal(expectedRateStr);

                    BigDecimal myAmount = litres.multiply(rate).setScale(2, RoundingMode.HALF_UP);
                    BigDecimal expectedAmount = new BigDecimal(expectedAmountStr).setScale(2, RoundingMode.HALF_UP);

                    String check = myAmount.compareTo(expectedAmount) == 0 ? "OK" : "WRONG";
                    totalAmount = totalAmount.add(myAmount);

                    System.out.printf("%s | My Amount: %s | Expected: %s | %s%n",
                            caseId, myAmount, expectedAmount, check);
                }
            }
        }

        System.out.println("\nTotal Accepted Rows: " + acceptedCount);
        System.out.println("Total of 20 Amounts: " + totalAmount);

        System.out.println("\n=== REFUSED MILK (NOT ACCEPTED) ===");
        try (BufferedReader br = new BufferedReader(new FileReader(csvPath.toFile()))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] cols = line.split(",", 11);
                String caseId = cols[0].trim();
                String expectedStatus = cols[7].trim();
                String why = cols.length > 10 ? cols[10].trim() : "";

                if (!"ACCEPTED".equalsIgnoreCase(expectedStatus)) {
                    System.out.printf("%s | Status: %s | Why: %s%n", caseId, expectedStatus, why);
                }
            }
        }
    }
}