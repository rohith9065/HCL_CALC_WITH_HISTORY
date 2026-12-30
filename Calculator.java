
import java.util.Scanner;
import java.util.Stack;
import java.util.InputMismatchException;

public class Calculator {

    float answer;
    Stack<Float> history = new Stack<>();
    Scanner sc = new Scanner(System.in);

    public void add(float number1, float number2) {
        answer = number1 + number2;
        history.push(answer);
        System.out.println("Addition: " + answer);
    }

    public void subtract(float number1, float number2) {
        answer = number1 - number2;
        history.push(answer);
        System.out.println("Subtraction: " + answer);
    }

    public void multiply(float number1, float number2) {
        answer = number1 * number2;
        history.push(answer);
        System.out.println("Multiplication: " + answer);
    }

    public void divide(float number1, float number2) {
        try {
            if(number2 == 0) {
                throw new ArithmeticException();
            }

            answer = number1 / number2;
            history.push(answer);
            System.out.println("Division: " + answer);
        }
        catch(ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }

    public void recentAnswer() {
        if(!history.empty()) {
            System.out.println("Recent Answer: " + history.peek());
        }
        else {
            System.out.println("No calculation history");
        }
    }

    public void showHistory() {
        System.out.println("Calculation History:");
        for(float value : history) {
            System.out.println(value);
        }
    }

    public boolean chooseOperations(){

        System.out.print("1.Addition    ");
        System.out.print("2.Subtraction    ");
        System.out.print("3.Multiplication    ");
        System.out.print("4.Division    ");
        System.out.print("5.Recent Answer    ");
        System.out.print("6.Show History    ");
        System.out.println("7.Exit");

        System.out.print("Enter Choice: ");

        int n;

        try {
            n = sc.nextInt();
        }
        catch(InputMismatchException e) {
            System.out.println("Please enter a valid number");
            sc.next();
            return true;
        }

        if(n >= 1 && n <= 4) {
            float num1, num2;
            try {
                System.out.print("Enter First Number: ");
                num1 = sc.nextFloat();
                System.out.print("Enter Second Number: ");
                num2 = sc.nextFloat();
            }
            catch(InputMismatchException e) {
                System.out.println("Please enter valid numbers");
                sc.nextLine();
                return true;
            }

            if(n == 1) {
                add(num1, num2);
            }
            else if(n == 2) {
                subtract(num1, num2);
            }
            else if(n == 3) {
                multiply(num1, num2);
            }
            else if(n == 4) {
                divide(num1, num2);
            }
        }
        else if(n == 5) {
            recentAnswer();
        }
        else if(n == 6) {
            showHistory();
        }
        else if(n == 7) {
            System.out.println("Thank You!");
            return false;
        }
        else {
            System.out.println("Invalid Choice");
        }
        return true;
    }
}
