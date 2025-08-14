import java.util.*;
class count_odd_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the number : ");
                int num=sc.nextInt();

                int count=0;

                for(int i=1; i<=num; i++){
			if(i%2==1){
				count++;
			}
                }
                System.out.println(count);
        }
}
