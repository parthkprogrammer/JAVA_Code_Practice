import java.util.*;

public class Demo {

	public static void main(String args[]) {

		 Scanner sc = new Scanner(System.in);
		 System.out.print("Enter the number of mobile numbers: ");
                 int size = sc.nextInt();

                 long[] mobileNumbers = new long[size];
		 
		 for (int i = 0; i < size; i++) {
			 System.out.print("Enter Mobile Number " + (i + 1) + ": ");
			 mobileNumbers[i] = sc.nextLong();
		 }
		 
		 System.out.println();
		 
		 for (int i = 0; i < mobileNumbers.length; i++) {
			 long temp = mobileNumbers[i];
                         int even = 0;
                         int odd = 0;

                         while (temp > 0) {
				 int digit = (int) (temp % 10);

                                 if (digit % 2 == 0) {
					 even++;
				 } else {
					 odd++;
				 }
				 
				 temp = temp / 10;
			 }
			 
			 System.out.print("Mobile Number " + (i + 1) + " is " + mobileNumbers[i]);
			 
			 if (odd == even) {
				 System.out.println(", it has " + odd + " odd " + even + " even, it is Balanced Number");
                         } else if (even > odd) {
				 System.out.println(", it has " + odd + " odd " + even + " even, it is Even Biased Number");
			 } else {
				 System.out.println(", it has " + odd + " odd " + even + " even, it is Odd Biased Number");
			 }
		 }
	}
}
