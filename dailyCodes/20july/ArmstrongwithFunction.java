import java.util.*;

public class ArmstrongwithFunction {

        public static void main(String args[]) {
/*
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter a number");
                int num = sc.nextInt();
*/
		public static int checkArmstrong(int num){
                int sum = 0;
	//	int backup = num;

                while(num > 0) {

                        int rem = num % 10;
			sum = sum + (rem * rem * rem);
			num = num / 10;

                }
		}

		for(int i = 1; i <= 1000; i++){
                 
		if(i == checkArmstrong(i){

			System.out.println("The Given Number is Armstrong Number");

		} else {

			System.out.println("The Given Number is Not Armstrong Number");

		}
		}

        }

}

