import java.util.Scanner;   
public class CountOccurrence {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int[]arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for(int i = 0;i< size;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element to count:");
        int target = sc.nextInt();
        int count = 0;
        for(int i = 0;i< size;i++){
            if(arr[i] == target){
                count++;
            }
        }
        System.out.println("Occurrence of the element: " + count);
    }
}
