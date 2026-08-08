import java.util.*;

public class SimpleIntersetLoops {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		for(int i = 1; i <= 3; i++) {
			
			System.out.println("Enter Principle");
                        double p = sc.nextDouble();
			
			System.out.println("Enter Rate");
                        double r = sc.nextDouble();
			
			System.out.println("Enter Year");
			double t = sc.nextDouble();

			double si = (p * r * t) / 100;
			System.out.println("SI = " +si);

		}
	}
}
