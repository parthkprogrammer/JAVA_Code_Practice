import java.util.*;
class pattern7 {                                                                                                                public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the number of rows : ");
                int rows = sc.nextInt();                                                                                                                                                                                                                        for(int i=0; i<rows; i++){
                        int num=rows;
                        for(int j=0; j<rows; j++){
                                System.out.print(num + " ");
				num--;
			}
                        System.out.println();                                                                                           }
        }                                                                                                               }
