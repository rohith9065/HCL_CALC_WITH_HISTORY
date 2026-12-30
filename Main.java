
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        boolean flag = true;
        System.out.println("CALCULATOR:");

        while (flag) {
            flag = calc.chooseOperations();

        }
    }
}
