import java.util.*;
class divisibleinrange_num {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter range from : ");
                int i=sc.nextInt();

                System.out.println("Enter range to : ");
                int num=sc.nextInt();
                
		if(i>num){
			while(i>=num){
				if(i%4==0 && i%5==0){
					System.out.println(i);
				}
				i--;
			}
		}else{
			while(i<=num){
                                if(i%4==0 && i%5==0){
                                        System.out.println(i);
                                }
                                i++;
                        }
		}
	}
}
