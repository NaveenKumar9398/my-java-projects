import java.util.Scanner;
class Calculator {
    protected double num1;
    protected double num2;

    public Calculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public void displayInfo() {
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
    }
}
class OperationCalculator extends Calculator {
    private double result;
    private String operation;

    public OperationCalculator(double num1, double num2, String operation) {
        super(num1, num2);
        this.operation = operation;
        calculate();
    }
    private void calculate() {
        switch (operation) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Error: Division by zero!");
                    result = Double.NaN;
                }
                break;
            default:
                System.out.println("Invalid operation!");
                result = Double.NaN;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Operation: " + operation);
        System.out.println("Result: " + result);
    }
}
public class SimpleCalculatorSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter operation (+, -, *, /): ");
        String operation = sc.next();

        OperationCalculator calc = new OperationCalculator(num1, num2, operation);

        System.out.println("\n--- Calculator Result ---");
        calc.displayInfo();

        sc.close();
    }
}
