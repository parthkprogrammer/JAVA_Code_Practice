import java.util.*;
class pattern6 {
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the number of rows : ");
                int rows = sc.nextInt();

                int num = 1;
                for(int i=0; i<rows; i++){
			int temp=num;
			for(int j=0; j<rows; j++){
				System.out.print(temp + " ");
				temp++;
			}
                        System.out.println();
			num = temp-1;
                }
                sc.close();
        }
}   
