import java.util.Scanner;

public class calculator { 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter first number:");
        double num1 = scan.nextDouble();

        System.out.println("Enter second number:");
        double num2 = scan.nextDouble();

        System.out.println("Using operators (+, -, *, /, %):");
        char ch = scan.next().charAt(0);

        double result = 0;
        boolean valid = true;

        switch (ch) {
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
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Cannot divide by zero.");
                    valid = false;
                }
                break;
            case '%':
                if (num2 != 0) {
                    result = num1 % num2;
                } else {
                    System.out.println("Cannot take modulus by zero.");
                    valid = false;
                }
                break;
            default:
                System.out.println("Invalid operator.");
                valid = false;
        }

        if (valid) {
            System.out.println(num1 + " " + ch + " " + num2 + " = " + result);
        }

        scan.close();
    }
}
