import java.util.Scanner;
import mathpack.MathOperations;

public class MathPackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose operation: 1) Absolute 2) Power 3) SquareRoot 4) CubeRoot");
        int choice = sc.nextInt();

        double result;
        switch (choice) {
            case 1:
                System.out.print("Enter number: ");
                result = MathOperations.absolute(sc.nextDouble());
                System.out.println("Absolute value = " + result);
                break;
            case 2:
                System.out.print("Enter base and exponent: ");
                result = MathOperations.power(sc.nextDouble(), sc.nextDouble());
                System.out.println("Power = " + result);
                break;
            case 3:
                System.out.print("Enter number: ");
                result = MathOperations.squareRoot(sc.nextDouble());
                System.out.println("Square root = " + result);
                break;
            case 4:
                System.out.print("Enter number: ");
                result = MathOperations.cubeRoot(sc.nextDouble());
                System.out.println("Cube root = " + result);
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}