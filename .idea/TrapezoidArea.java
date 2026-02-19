import java.util.Scanner;

public class TrapezoidArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input lengths of parallel sides
        System.out.print("Enter length of first parallel side (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter length of second parallel side (b): ");
        double b = sc.nextDouble();

        // Input height
        System.out.print("Enter height (h): ");
        double h = sc.nextDouble();

        // Calculate area
        double area = h * (a + b) / 2;

        // Display result
        System.out.println("Area of the trapezoid = " + area);

        sc.close();
    }
}
