import java.util.*;

public class Day5MaxOfEachTriangle {

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter The Size Of 2D Array");
                int row = sc.nextInt();
                int col = sc.nextInt();

                int arr[][] = new int[row][col];

                System.out.println("Enter The Elements");

                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                arr[i][j] = sc.nextInt();
                        }
                }

		System.out.println("\nMaximum element in each row:");
		for(int i = 0; i < row; i++) {
			int max = arr[i][0];
			for(int j = 1; j < col; j++) {
				if(arr[i][j] > max) {
					max = arr[i][j];
				}
			}
			
			System.out.println("Row " + (i + 1) + " : " + max);
		}
	}
}
