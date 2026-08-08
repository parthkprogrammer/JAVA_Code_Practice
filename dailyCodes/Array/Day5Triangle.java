import java.util.*;

public class Day2Triangle {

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

		System.out.println("Diagonal Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
				if(i == j){
					System.out.println(arr[i][j]);
				}
                        }
                }


                System.out.println("Upper Triangle Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i < j){                                                                         System.out.println(arr[i][j]);
                                }
                        }
                }


                System.out.println("Lower Triangle Elements Are : ");
                for(int i = 0; i < row; i++) {
                        for(int j = 0; j < col; j++) {
                                if(i > j){                                                                         System.out.println(arr[i][j]);
                                }
                        }
                }
	}
}
