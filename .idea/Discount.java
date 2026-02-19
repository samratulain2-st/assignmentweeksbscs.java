import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input original selling price
        System.out.print("Enter original selling price: ");
        double originalPrice = sc.nextDouble();

        // Input discount percentage
        System.out.print("Enter discount percentage: ");
        double discountPercent = sc.nextDouble();

        // Calculate discounted selling price
        double discount = (originalPrice * discountPercent) / 100;
        double discountedPrice = originalPrice - discount;

        // Output result
        System.out.println("Discounted Selling Price = " + discountedPrice);

        sc.close();
        
    }
}
