import java.util.*;

public class Day2SumTriangle {

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter The Size Of 2D Array");
                int row = sc.nextInt();
                int col = sc.nextInt();

                int arr[][] = new int[row][col];

		int SumOfAll = 0;
		int SumOfDiagonal = 0;
		int SumOfUpper = 0;
		int SumOfLower = 0;

                System.out.println("Enter The Elements");

                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                arr[i][j] = sc.nextInt();
				SumOfAll += arr[i][j];
                        }
                }

                System.out.println("Diagonal Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i == j){
                                        System.out.println(arr[i][j]);
					SumOfDiagonal += arr[i][j];
                                }
                        }
                }


                System.out.println("Upper Triangle Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i < j){
					System.out.println(arr[i][j]);
					SumOfUpper += arr[i][j];
                                }
                        }
                }

		System.out.println("Upper Triangle Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i > j){
					System.out.println(arr[i][j]);
					SumOfLower += arr[i][j];
                                }
                        }
                }

		System.out.println("Sum Of All Elements Are : " +SumOfAll);
		System.out.println("Sum Of Diagonal Elements Are : " +SumOfDiagonal);
		System.out.println("Sum Of Upper Elements Are : " +SumOfUpper);
		System.out.println("Sum Of Lower Elements Are : " +SumOfLower);

	}
}
