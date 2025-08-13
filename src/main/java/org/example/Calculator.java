package org.example;

import java.util.Scanner;

/**
 * Hello world!
 */
public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter the first number: ");
            int firstNumber = scanner.nextInt();
            System.out.println("Enter the operand (+, -, :, *) or 'q' to quit: ");
            int operator = scanner.next().charAt(0);
            if (operator == 'q'){
                System.out.println("Goodbye!");
                break;
            }
            System.out.println("Enter the second number: ");
            int secondNumber = scanner.nextInt();
            int result;
            switch (operator) {
                case '+':
                    result = firstNumber + secondNumber;
                    break;
                case '-':
                    result = firstNumber - secondNumber;
                    break;
                case '*':
                    result = firstNumber * secondNumber;
                    break;
                case '/':
                    if (secondNumber == 0) {
                        System.out.println("You can't divide by zero");
                        continue;
                    }
                    result = firstNumber / secondNumber;
                    break;
                    default:
                        System.out.println("Invalid operator");
                        continue;
            }
            System.out.println("Result: " + result);
        }
        scanner.close();
    }
}
