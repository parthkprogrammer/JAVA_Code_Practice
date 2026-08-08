import java.util.*;

public class Day5TransposeOfMatrix {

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

		System.out.println("Given Matrix : ");

                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                 System.out.print(arr[i][j] + " ");
                        }
			System.out.println();
                }

		System.out.println("Transpose Of Matrix : ");
		for(int j = 0; j < arr[0].length; j++) {
			for(int i = 0; i < arr.length; i++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
        }
}
