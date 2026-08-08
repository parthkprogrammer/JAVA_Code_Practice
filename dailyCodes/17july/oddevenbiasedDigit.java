import java.util.*;

public class oddevenDigit {

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter a number");
                int num = sc.nextInt();

                int count1 = 0;
                int count2 = 0;

                while(num > 0) {

                        int rem = num % 10;
                        if(rem % 2 == 1) {

                                count1++;

                        } else {

                                count2++;

                        }
                                num = num / 10;

                }

                System.out.println("Odd number count : " +count1);
                System.out.println("Even number count : " +count2);

		if(count1 > count2) {

			System.out.println("The Given Number Is Odd Biased");

		} else if(count1 < count2) {

			System.out.println("The Given Number Is Even Biased");

		} else {

			System.out.println("The Given Number Has Equal Number Of Odd And Even Numbers");

		}

        }

}
