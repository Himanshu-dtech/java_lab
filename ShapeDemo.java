import java.util.Scanner;
import shapes.*;

public class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose shape: 1) Square 2) Rectangle 3) Circle 4) Triangle");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Side length: ");
                Square sq = new Square(sc.nextDouble());
                System.out.printf("Area = %.2f, Perimeter = %.2f\n", sq.area(), sq.perimeter());
                break;
            case 2:
                System.out.print("Length and width: ");
                Rectangle rect = new Rectangle(sc.nextDouble(), sc.nextDouble());
                System.out.printf("Area = %.2f, Perimeter = %.2f\n", rect.area(), rect.perimeter());
                break;
            case 3:
                System.out.print("Radius: ");
                Circle cir = new Circle(sc.nextDouble());
                System.out.printf("Area = %.2f, Perimeter = %.2f\n", cir.area(), cir.perimeter());
                break;
            case 4:
                System.out.print("Three sides (a b c): ");
                Triangle tri = new Triangle(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
                System.out.printf("Area = %.2f, Perimeter = %.2f\n", tri.area(), tri.perimeter());
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}