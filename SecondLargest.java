import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements (at least 2): ");
        int n = sc.nextInt();

        int[] array = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }

        int largest = array[0];
        int secondLargest = array[0];

        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                secondLargest = largest;
                largest = array[i];
            } else if (array[i] > secondLargest && array[i] != largest) {
                secondLargest = array[i];
            }
        }

        System.out.println(" ");
        System.out.println("Second Largest: " + secondLargest);
        sc.close();
    }
}