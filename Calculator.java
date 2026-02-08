public class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int square(int a) {
        return a * a;
    }
}

public class Main {
    public static void main(String[] args) {

        Calculator cal = new Calculator();

        // 1. (3 * 4 + 5 * 7)²
        int exp1 = cal.square(
                cal.add(
                        cal.multiply(3, 4),
                        cal.multiply(5, 7)
                )
        );

        // 2. (4 + 7)² + (8 + 3)²
        int exp2 = cal.add(
                cal.square(cal.add(4, 7)),
                cal.square(cal.add(8, 3))
        );

        System.out.println("Result of expression 1: " + exp1);
        System.out.println("Result of expression 2: " + exp2);
    }
}
