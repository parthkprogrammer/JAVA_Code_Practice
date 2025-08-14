import java.util.*;
class suminrange_odd_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter range from : ");
                int i=sc.nextInt();

                System.out.println("Enter range to : ");
                int num=sc.nextInt();

                int sum=0;

                while(i<=num){
			if(i%2!=0){
				sum+=i;
			}
                        i++;
                }
                System.out.println(sum);
        }
}
