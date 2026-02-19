import java.util.Scanner;

public class PercentageCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Taking input from the user
        System.out.print("Enter total obtained marks: ");
        double obtainedMarks = input.nextDouble();

        System.out.print("Enter maximum marks: ");
        double maximumMarks = input.nextDouble();

        // Checking to avoid division by zero
        if (maximumMarks <= 0) {
            System.out.println("Maximum marks must be greater than zero.");
        } else {
            // Calculating percentage
            double percentage = (obtainedMarks / maximumMarks) * 100;

            // Displaying result
            System.out.println("Percentage: " + percentage + "%");
        }

        input.close();
    }
}
