import java.util.Scanner;
public class FindSpecificElementPosition {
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
        System.out.print("Enter the element to find position for: ");
        int target = scanner.nextInt();
        int position = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                position = i;
                break;
            }
        }
        if (position != -1) {
            System.out.println("Position index of " + target + ": " + position);
        } else {
            System.out.println(target + " was not found in the array.");
        }
        scanner.close();
    }
}