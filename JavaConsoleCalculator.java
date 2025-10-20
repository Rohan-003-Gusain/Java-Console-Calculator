package JavaConsoleCalculator;

import java.util.Scanner;

public class JavaConsoleCalculator {

    
    public static double add(double a, double b) { 
        return a + b; 
    } 

    public static double subtract(double a, double b) { 
        return a - b; 
    }

    public static double multiply(double a, double b) { 
        return a * b; 
    }

    public static Double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return null;
        }
        return a / b;
    }

    public static void printResult(double result) {
        if (result == (int) result) {
            System.out.println("Result: " + (int) result);
        } else {
            System.out.println("Result: " + result);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = true;

        System.out.println("<--- Welcome to Java Console Calculator --->");

        while (exit) {
            System.out.println("Select the operation you want to perform:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice----: ");

            if (sc.hasNextInt()) {
                int choice = sc.nextInt();

                if(choice >= 1 && choice <= 4) {

                    System.out.print("Enter first number: ");
                    double num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    double num2 = sc.nextDouble();

                    Double result = null;

                    switch (choice) {
                        case 1: 
                        result = add(num1, num2);
                        break;

                        case 2: 
                        result = subtract(num1, num2);
                        break;

                        case 3: 
                        result = multiply(num1, num2);
                        break;

                        case 4: 
                        result = divide(num1, num2);
                        break;
                    }
                    if (result != null) {
                        printResult(result);
                    }
                    System.out.println("-----------------------------------------");

                } else if (choice == 5) {
                    System.out.println("<--- Exiting the Calculator --->");
                    exit = false;

                } else {

                    System.out.println("Invalid choice, Please select a valid choice!");
                }

            } else {

                System.out.println("Invalid choice, Please select a valid choice!");
                sc.next();
                continue;
            }
        }
        sc.close();
        
    }
}
