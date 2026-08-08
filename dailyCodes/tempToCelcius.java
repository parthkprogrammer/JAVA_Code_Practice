import java.util.Scanner;

public class tempToCelcius {

	// Scenario 1
	
	pubimport java.util.Scanner;lic static void convert1() {

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Temperature in Celsius: ");
                double c = sc.nextDouble();
                double f = (c * 9 / 5) + 32;
                System.out.println("Fahrenheit = " + f);
	}
	
	// Scenario 2
        
	public static void convert2(double c) {
		
		double f = (c * 9 / 5) + 32;
		System.out.println("Fahrenheit = " + f);
	}
	
	// Scenario 3
	
	public static double convert3(double c) {
		
		return (c * 9 / 5) + 32;
	}
	public static void main(String args[]) {
		
		convert1();
		convert2(30);
		
		double ans = convert3(30);
		System.out.println("Fahrenheit = " + ans);
	}
}
