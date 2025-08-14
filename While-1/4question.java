import java.util.*;
class square_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the number : ");
                int num=sc.nextInt();
                
		int i = num;

                while(i>=1){
			System.out.println(i*i);
                        i--;
                }
        }
}
