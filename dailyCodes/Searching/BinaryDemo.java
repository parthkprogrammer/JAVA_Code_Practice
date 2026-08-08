/*
 *   1. Faster search than Linear
 *   2. Suitable for large dataset
 *   3. Data must be sorted
 *   4. Steps ----->   a. Sort
 *                     b. Rotate mid
 *                     c. Searching T(n) = O(log n)
 *
 */

import java.util.*;

public class BinaryDemo {

        public static void searchBinary(int[] arr, int search) {
		int start = 0;
		int end = arr.length - 1;
		while(start <= end) {
			int mid = (start + end) / 2;
			if(arr[mid] == search) {
                                System.out.println("Found");
                                break;
			} else if(arr[mid] < search){
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		System.out.println("Not Found");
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
                searchBinary(arr,search);
        }
}
