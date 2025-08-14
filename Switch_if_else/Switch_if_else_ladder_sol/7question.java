import java.util.*;
class Movie_Subscription {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Movie Subscription Plans:");
		System.out.println("1. Platinum Plan - ₹799");
		System.out.println("2. Gold Plan - ₹599");
		System.out.println("3. Silver Plan - ₹399");
		System.out.println("4. Bronze Plan - ₹199");
		System.out.println("5. Free Plan - Less than ₹199 with limited access");

		System.out.print("Enter your budget for the subscription: ₹");
		int budget = sc.nextInt();

		if(budget>=799){    
			System.out.println("You can buy the Platinum Plan.");
	       	}else if(budget>=599){
			System.out.println("You can buy the Gold Plan.");
	       	}else if(budget>=399){
			System.out.println("You can buy the Silver Plan.");
	       	}else if(budget>=199){
			System.out.println("You can buy the Bronze Plan.");
		}else{
		       	System.out.println("You are eligible for the Free Plan with limited access.");
		}
		sc.close();
    }
}
