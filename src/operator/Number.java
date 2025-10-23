package operator;

public class Number {

    public String getOperatorResults(int a, int b) {
        // Operasi aritmetika
        int sum = a + b;
        int product = a * b;

        // Operasi perbandingan
        boolean isEqual = (a == b);

        // Operasi logika
        boolean logicalAnd = (a > 0 && b > 0);
        boolean logicalOr = (a < 0 || b > 0);

        // Menggabungkan hasil menjadi string
        String result = "Sum: " + sum + "\n" +
                        "Product: " + product + "\n" +
                        "Is Equal: " + isEqual + "\n" +
                        "Logical AND: " + logicalAnd + "\n" +
                        "Logical OR: " + logicalOr;

        return result;
    }
}
