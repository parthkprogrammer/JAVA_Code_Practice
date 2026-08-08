import java.util.*;
public class MarksLoops {

	public static void main (String args[]) {

		Scanner sc = new Scanner(System.in);

		for(int i = 1; i <= 3; i++) {

			System.out.println("Enter your HSC percentage");
			double per = sc.nextDouble();

			if(per >= 35.0) {

				System.out.println("Congratulations");
				System.out.println("Pass");

			} else {

				System.out.println("Fail");

			}

			System.out.println("All the best !!");

		}
	}
}
