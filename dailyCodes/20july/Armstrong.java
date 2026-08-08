import java.util.*;

public class Armstrong {

        public static void main(String args[]) {

//                Scanner sc = new Scanner(System.in);
  //              System.out.println("Enter a number");
    //            int num = sc.nextInt();
                
		for(int num = 1; num <= 1000; num++){

                int sum = 0;
		int backup = num;
		int temp = num;

                while(temp > 0) {

                        int rem = temp % 10;
			sum = sum + (rem * rem * rem);
			temp = temp / 10;

                }

		if(backup == sum){

			System.out.println(sum+ " The Given Number is Armstrong Number");

		} /*else {

			System.out.println("The Given Number is Not Armstrong Number");

		}*/

        }

}
}
