public class Calculator {
    public Calculator() {
    }

    public int add(String expression) {
        String[] parts = expression.split("plus");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid expression");
        }
        int num1 = Integer.parseInt(parts[0].trim());
        int num2 = Integer.parseInt(parts[1].trim());
        return num1 + num2;
    }
}