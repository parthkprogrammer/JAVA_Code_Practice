import java.util.*;
class first_3digit_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the number : ");
                int num=sc.nextInt();
                
		int i=0;
                while(i<num){
                        System.out.println(num+""+i+"");
			i++;
                }
        }
}
