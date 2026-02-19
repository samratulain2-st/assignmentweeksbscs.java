public class lab04 {
    public static void main(String[] args) {
        // Array storing the student's scores
        int[] scores = {85, 90, 78, 92, 88};
        
        int sum = 0; // Variable to store the total sum
        
        // Loop through the array to calculate sum
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        
        // Calculate average
        double average = (double) sum / scores.length;
        
        // Print the average
        System.out.println("Average score: " + average);
    }
}

