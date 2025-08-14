import java.util.*;
class divisible5_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter range from : ");
                int i=sc.nextInt();

                System.out.println("Enter range to : ");
                int num=sc.nextInt();

                while(i<=num){
			if(i%5==0){
				System.out.println(i);
			}
                        i++;
                }
        }
}
