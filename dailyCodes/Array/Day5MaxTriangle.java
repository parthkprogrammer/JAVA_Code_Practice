import java.util.*;

public class Day5MaxTriangle {

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter The Size Of 2D Array");
                int row = sc.nextInt();
                int col = sc.nextInt();

                int arr[][] = new int[row][col];

		int maxAll = arr[0][0];
		int maxDiagonal = arr[0][0];
		int maxUpper = arr[0][0];
		int maxLower = arr[0][0];

                System.out.println("Enter The Elements");

                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                arr[i][j] = sc.nextInt();
				if(maxAll < arr[i][j]) {
					maxAll = arr[i][j];
				}

                        }
                }

                System.out.println("Diagonal Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i == j){
                                        System.out.println(arr[i][j]);
                                        if(maxDiagonal < arr[i][j]) {
						maxDiagonal = arr[i][j];
					}
                                }
                        }
                }

                System.out.println("Upper Triangle Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i < j){
                                        System.out.println(arr[i][j]);
                                        if(maxUpper < arr[i][j]) {
						maxUpper = arr[i][j];
					}
                                }
                        }
                }

                System.out.println("Lower Triangle Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i > j){
                                        System.out.println(arr[i][j]);
                                        if(maxLower < arr[i][j]) {
						maxLower = arr[i][j];
					}
				}
			}
                }

                System.out.println("Max Of All Elements Are : " +maxAll);
                System.out.println("Max Of Diagonal Elements Are : " +maxDiagonal);
                System.out.println("Max Of Upper Elements Are : " +maxUpper);
                System.out.println("Max Of Lower Elements Are : " +maxLower);

        }
}
