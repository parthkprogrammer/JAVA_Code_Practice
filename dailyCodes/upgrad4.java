public class SimpleInterestDemo {

	public static void main(String args[]){
		simpleInterest1();
		double ans = simpleInterest2();
		System.out.println("Simple Interest = " + ans);

		Scanner sc = new Scanner(System.in);
            System.out.println("Scene 3");
            System.out.print("Enter Principal: ");
            double p = sc.nextDouble();

            System.out.print("Enter Rate: ");
            double r = sc.nextDouble();

            System.out.print("Enter Years: ");
            double t = sc.nextDouble();
                double ans3 = simpleInterest3(p,r,t);
		System.out.println("Simple Interest = " + ans3);
	}

 
    // No Arguments, No Return Value
        public static void simpleInterest1() {
	    
	    Scanner sc = new Scanner(System.in);
            System.out.println("Scene 1");
            System.out.print("Enter Principal: ");
            double p = sc.nextDouble();

            System.out.print("Enter Rate: ");
            double r = sc.nextDouble();

            System.out.print("Enter Years: ");
            double t = sc.nextDouble();

            double si = (p * r * t) / 100;
            System.out.println("Simple Interest = " + si);
	}
    // No Arguments, Return Value
	public static double simpleInterest2() {

	    Scanner sc = new Scanner(System.in);
            System.out.println("Scene 2");
            System.out.print("Enter Principal: ");
            double p = sc.nextDouble();

            System.out.print("Enter Rate: ");
            double r = sc.nextDouble();

            System.out.print("Enter Years: ");
            double t = sc.nextDouble();

            double si = (p * r * t) / 100;

	    return si;
	}
    // Arguments, Return value
	public static double simpleInterest3(double p, double r, double t) {

		double si = (p * r * t) / 100;

		return si;
	}


    }
}		
