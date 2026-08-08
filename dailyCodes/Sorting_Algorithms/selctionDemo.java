import java.util.*;

public class sortingDemo {

	private static int[] selectionSort(int [] arr) {

		for(int i = 0; i < arr.length - 1; i++) {
			int temp = 0;

			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] > arr[j]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return arr;
	}

                          
	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Array Size");
		int size = sc.nextInt();

		int arr[] = new int[size];
		System.out.println("Enter The Array Elements");

		for(int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Sorted Array Using Selection Sorting Algorithms");
		int[] result = selectionSort(arr);
		System.out.println("Sorted Array:");
		for(int i = 0; i < result.length; i++) {
			System.out.println(result[i] + " ");
		}
	}
}
