package homeworks;

import java.util.Scanner;

public class H3 {
    public static void main(String[] args) {
//    binaryArithmetic();
        areaOfTriangle();
    }

    public static void binaryArithmetic() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double nr1 = scanner.nextDouble();

        System.out.print("Enter another number: ");
        double nr2 = scanner.nextDouble();

        System.out.print("Select one arithmetic operator: ");
        char operator = scanner.next().charAt(0);

        double result;

        switch (operator){
            case '+':
                result = nr1 + nr2;
                System.out.println("The result is " +result);
                break;

            case '-':
                result = nr1 - nr2;
                System.out.println("The result is " +result);
                break;

            case '*':
                result = nr1 * nr2;
                System.out.println("The result is " +result);
                break;

            case '/':
                result = nr1 / nr2;
                System.out.println("The result is " +result);
                break;

            default:
                System.out.println("Congrats! You did something wrong!");
        }
    }

    public static void areaOfTriangle(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of the triangle: ");
        double side = scanner.nextDouble();

        System.out.print("Enter the height of the triangle: ");
        double height = scanner.nextDouble();

        double areaTriangle = side * height / 2;
        System.out.println(areaTriangle);
    }

    public static void unaryOperators(){

    }
}
