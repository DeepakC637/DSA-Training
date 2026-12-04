import java.util.Arrays;
import java.util.Scanner;

public class HighestSort{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = scanner.nextInt();

        if (n < 3) {
            System.out.println("Please enter at least 3 student marks.");
            return;
        }

        int[] marks = new int[n];
        System.out.println("Enter marks for " + n + " students:");
        for (int i = 0; i < n; i++) {
            marks[i] = scanner.nextInt();
        }

        for (int i = 1; i < marks.length; i++) {
            int key = marks[i];
            int j = i - 1;

            while (j >= 0 && marks[j] > key) {
                marks[j + 1] = marks[j];
                j--;
            }
            marks[j + 1] = key;
        }
        System.out.println("\nSorted Marks (Ascending): " + Arrays.toString(marks));
        System.out.println("Highest Three Marks:");
        System.out.println("1st Highest: " + marks[n - 1]);
        System.out.println("2nd Highest: " + marks[n - 2]);
        System.out.println("3rd Highest: " + marks[n - 3]);
        scanner.close();
    }
}