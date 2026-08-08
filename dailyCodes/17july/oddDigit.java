import java.util.*;

public class oddDigit {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();

		int count = 0;

		while(num > 0) {

			int rem = num % 10;
			if(rem % 2 == 1) {

				count++;
			
			}
				num = num / 10;

		}

		System.out.println(count);

	}

}
