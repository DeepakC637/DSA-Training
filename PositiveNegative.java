import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] array = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }

        int positiveCount = 0;
        int negativeCount = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 0) {
                positiveCount++;
            } else {
                negativeCount++;
            }
        }

        System.out.println(" ");
        System.out.println("Positive Count: " + positiveCount);
        System.out.println("Negative Count: " + negativeCount);
        sc.close();
    }
}