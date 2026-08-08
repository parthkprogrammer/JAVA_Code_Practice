import java.util.*;

public class Day5MatrixAddition {

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter The Size Of 2D Array1 : ");
                int row1 = sc.nextInt();
                int col1 = sc.nextInt();

                int arr1[][] = new int[row1][col1];

                System.out.println("Enter The Elements Of Array1 : ");

                for(int i = 0; i < row1; i++) {
                        for(int j = 0; j < col1; j++) {
                                arr1[i][j] = sc.nextInt();
                        }
                }

		System.out.println("Enter The Size Of 2D Array2 : ");
                int row2 = sc.nextInt();
                int col2 = sc.nextInt();

		int arr2[][] = new int[row2][col2];

		System.out.println("Enter The Elements Of Array2 : ");

                for(int i = 0; i < row2; i++) {
                        for(int j = 0; j < col2; j++) {
                                arr2[i][j] = sc.nextInt();
                        }
                }

		int sum[][] = new int[row1][col1];
		
		if(arr1.length != arr2.length || arr1[0].length != arr2[0].length) {
			System.out.println("Matrix addition is not possible");
		} else {
			for(int i = 0; i < arr1.length; i++) {
				for(int j = 0; j < arr1[0].length; j++) {
					sum[i][j] = arr1[i][j] + arr2[i][j];
				}
			}
		}
		System.out.println("Print The Solution Array : ");
		for(int i = 0; i < sum.length; i++) {
			for(int j = 0; j < sum.length; j++) {
				System.out.print(sum[i][j] + " ");
                        }
                        System.out.println();
                }
        }
}
