import java.util.Scanner;
 
class Calculator {
    
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public int subtract(int a, int b) {
        return a - b;
    }
    
    public double multiply(double a, double b) {
        return a * b;
    }
    
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return (double) a / b;
    }
}

public class CalculatorApp {
    
    private Scanner scanner;
    private Calculator calculator;
    
    public CalculatorApp() {
        scanner = new Scanner(System.in);
        calculator = new Calculator();
    }
    
    public void performAddition() {
        System.out.println("\n1. Add two integers");
        System.out.println("2. Add two decimals");
        System.out.println("3. Add three integers");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            System.out.print("Enter two integers: ");
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            System.out.println("Result: " + calculator.add(a, b));
        } else if (choice == 2) {
            System.out.print("Enter two decimals: ");
            double a = scanner.nextDouble();
            double b = scanner.nextDouble();
            System.out.println("Result: " + calculator.add(a, b));
        } else if (choice == 3) {
            System.out.print("Enter three integers: ");
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            System.out.println("Result: " + calculator.add(a, b, c));
        }
    }
    
    public void performSubtraction() {
        System.out.print("\nEnter two integers: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Result: " + calculator.subtract(a, b));
    }
    
    public void performMultiplication() {
        System.out.print("\nEnter two decimals: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        System.out.println("Result: " + calculator.multiply(a, b));
    }
    
    public void performDivision() {
        try {
            System.out.print("\nEnter two integers: ");
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            System.out.println("Result: " + calculator.divide(a, b));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void mainMenu() {
        System.out.println("Welcome to the Calculator Application!");
        boolean running = true;
        
        while (running) {
            System.out.println("\n1. Add Numbers");
            System.out.println("2. Subtract Numbers");
            System.out.println("3. Multiply Numbers");
            System.out.println("4. Divide Numbers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1: performAddition(); break;
                case 2: performSubtraction(); break;
                case 3: performMultiplication(); break;
                case 4: performDivision(); break;
                case 5: 
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default: System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
    
    public static void main(String[] args) {
        CalculatorApp app = new CalculatorApp();
        app.mainMenu();
    }
}