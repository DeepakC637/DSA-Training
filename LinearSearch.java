import java.util.Scanner;
public class LinearSearch{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size = sc.nextInt();
		int[]arr = new int[size];
		System.out.println("Enter the elements of the array:");
		for(int i = 0;i< size;i++){
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the element to search:");
		int target = sc.nextInt();
		int found = -1;
		for(int i = 0;i< size;i++){
			if(arr[i] == target){
				found = i;
				break;
			}
		}
		if(found != -1){
			System.out.println("Element found :" + found);
		}else{
			System.out.println("Element not found");
		}
	}
}