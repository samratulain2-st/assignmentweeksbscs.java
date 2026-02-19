import java.util.Scanner;

public class PriceCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter discounted selling price: ");
        double discountedPrice = sc.nextDouble();

        System.out.println("Enter discount percentage: ");
        double discountPercentage = sc.nextDouble();

        double originalPrice = discountedPrice / (1 - discountPercentage / 100);

        System.out.println("Original selling price = " + originalPrice);

        sc.close();
    }
}
