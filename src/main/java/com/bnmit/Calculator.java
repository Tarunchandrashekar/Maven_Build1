package com.bnmit;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Java Console Calculator ===");
        
        // Input first number
        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();
        
        // Input operator
        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        
        // Input second number
        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();
        
        double result;
        boolean validOperation = true;

        // Determine the operation based on the operator
        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                // Handle division by zero error
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    validOperation = false;
                    result = 0;
                } else {
                    result = num1 / num2;
                }
                break;
            default:
                System.out.println("Error: Invalid operator entered.");
                validOperation = false;
                result = 0;
                break;
        }

        // Print the result if the operation was valid
        if (validOperation) {
            System.out.println("\nResult: " + num1 + " " + operator + " " + num2 + " = " + result);
        }
        
        // Close the scanner resource
        scanner.close();
    }
}
