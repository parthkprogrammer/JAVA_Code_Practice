import java.util.*;

public class Day2SumOfArray {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Size Of Array");
		int size = sc.nextInt();
		int arr[] = new int[size];

		System.out.println("Enter The Elements");
		for(int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();

		}

		int SumOfAll = 0;
		int SumOfEven = 0;
		int SumOfOdd = 0;

	        for(int i = 0; i < size; i++) {

			SumOfAll += arr[i];
			if(arr[i] % 2 == 0)
				SumOfEven += arr[i];
			else
				SumOfOdd += arr[i];

		}
		
		System.out.println("Sum Of All Elements In Array : " +SumOfAll);
		System.out.println("Sum Of All Even Elements In Array : " +SumOfEven);
		System.out.println("Sum Of All Odd Elements In Array : " +SumOfOdd);
	}
}
