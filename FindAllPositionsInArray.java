import java.util.ArrayList;
import java.util.Scanner;
public class FindAllPositionsInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            scanner.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.print("Enter the element to search for: ");
        int target = scanner.nextInt();
        ArrayList<Integer> positions = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                positions.add(i);
            }
        }
        if (!positions.isEmpty()) {
            System.out.println(target + " found at index: " + positions);
        } else {
            System.out.println(target + " is not found in the array.");
        }

        scanner.close();
    }
}