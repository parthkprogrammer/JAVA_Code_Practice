import java.util.*;

public class Armstrong {

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter a number");
                int num = sc.nextInt();

                int sum = 0;
		int backup = num;

                while(num > 0) {

                        int rem = num % 10;
			sum = sum + (rem * rem * rem);
			num = num / 10;

                }

		if(backup == sum){

			System.out.println("The Given Number is Armstrong Number");

		} else {

			System.out.println("The Given Number is Not Armstrong Number");

		}

        }

}
