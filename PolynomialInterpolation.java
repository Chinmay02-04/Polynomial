import java.io.*;
import java.math.BigInteger;
import java.nio.file.*;
import java.util.regex.*;
public class PolynomialInterpolation {
    public static void main(String[] args) throws Exception {
        String json1 = Files.readString(Paths.get("testcase1.json"));
        String json2 = Files.readString(Paths.get("testcase2.json"));
        System.out.println("---- Testcase 1 ----");
        printConstant(json1);
        System.out.println("---- Testcase 2 ----");
        printConstant(json2);
    }
    private static void printConstant(String jsonInput) {
        // Regex to capture first base and value
        Pattern p = Pattern.compile("\"base\"\\s*:\\s*\"(\\d+)\"\\s*,\\s*\"value\"\\s*:\\s*\"([0-9A-Za-z]+)\"");
        Matcher m = p.matcher(jsonInput);
        if (m.find()) {
            int base = Integer.parseInt(m.group(1));
            String valueStr = m.group(2);
            BigInteger c = new BigInteger(valueStr, base);
            System.out.println("Constant term (c) = " + c + "\n");
        } else {
            System.out.println("❌ Error: No valid point found\n");
        }
    }
}
