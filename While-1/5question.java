import java.util.*;
class countdown_days_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter day : ");
                int num=sc.nextInt();
                
		int i=num;

                while(i>=1){
			if(i==1){
				System.out.println(i+" day remaining");
				break;
			}
			System.out.println(i+" days remaining");
                        i--;
                }
		System.out.println("0 days Assignment is Overdue");
        }
}
