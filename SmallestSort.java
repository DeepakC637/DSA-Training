import java.util.Arrays;
import java.util.Scanner;
public class SmallestSort{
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
        for (int i = 0; i < marks.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < marks.length; j++) {
                if (marks[j] < marks[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = marks[minIndex];
            marks[minIndex] = marks[i];
            marks[i] = temp;
        }
        System.out.println("\nSorted Marks (Ascending): " + Arrays.toString(marks));
        System.out.println("Smallest Three Marks:");
        System.out.println("1st Smallest: " + marks[0]);
        System.out.println("2nd Smallest: " + marks[1]);
        System.out.println("3rd Smallest: " + marks[2]);
        scanner.close();
    }
}