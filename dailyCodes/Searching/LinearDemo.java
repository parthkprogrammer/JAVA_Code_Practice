/*   
 *   1. Slow search T(n) = O(n)
 *   2. Suitable for small data
 *   3. Data sorting is not compulsory
 *   4. Case ----->   best case : 1st position
 *                    avg case : middle position 
 *                    worst case : last position
 *
 */

import java.util.*;

public class LinearDemo {

	public static void searchLinear(int[] arr, int search) {
	int flag = 0;
	for(int i = 0; i < arr.length; i++) {
		if(arr[i] == search) {
			flag = 1;
			System.out.println("Found");
			break;
		}
	}
	if(flag == 0) {
		System.out.println("Not Found");
	}
}

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Size Of Array : ");
		int size = sc.nextInt();
		int arr[] = new int[size];

		System.out.println("Enter The  Array Elements : ");
		for(int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Enter The Search Element : ");
		int search = sc.nextInt();
		searchLinear(arr,search);
	}
}
