import java.io.FileReader;
import java.util.*;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class PolynomialSolver {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java PolynomialSolver <filename>");
            return;
        }

        String filename = args[0];

        try {
            // Step 1: Read JSON file
            JSONParser parser = new JSONParser();
            JSONObject jsonObject = (JSONObject) parser.parse(new FileReader(filename));

            // Extract keys
            JSONObject keys = (JSONObject) jsonObject.get("keys");
            int n = Integer.parseInt(keys.get("n").toString());
            int k = Integer.parseInt(keys.get("k").toString());

            // Step 2: Extract first k points
            List<Double> xList = new ArrayList<>();
            List<Double> yList = new ArrayList<>();

            for (int i = 1; i <= k; i++) {
                JSONObject point = (JSONObject) jsonObject.get(String.valueOf(i));
                if (point == null) continue;

                int base = Integer.parseInt(point.get("base").toString());
                String value = point.get("value").toString();

                double y = new java.math.BigInteger(value, base).doubleValue();
                double x = i;

                xList.add(x);
                yList.add(y);
            }

            // Step 3: Lagrange interpolation at x = 0
            double result = 0;
            for (int i = 0; i < k; i++) {
                double xi = xList.get(i);
                double yi = yList.get(i);
                double term = yi;

                for (int j = 0; j < k; j++) {
                    if (i != j) {
                        double xj = xList.get(j);
                        term *= (0 - xj) / (xi - xj);
                    }
                }
                result += term;
            }

            System.out.println("Constant term (c) = " + Math.round(result));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}






//first answer is 3
// second is 1