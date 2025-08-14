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

		int plan;
		if(budget>=799){
			plan = 5;
		}else if(budget<799 && budget>=599){
			plan = 4;
		}else if(budget<599 && budget>=399){
			plan = 3;
		}else if(budget<399 && budget>=199){
			plan = 2;
		}else if(budget>0 && budget<199){
			plan = 1;
		}else{
			plan=0;
		}

		switch(plan) {

			case 5:
				System.out.println("You can buy the Platinum Plan.");
				break;
			case 4:
				System.out.println("You can buy the Gold Plan.");
	                 	break;
			case 3:
				System.out.println("You can buy the Silver Plan.");
				break;
			case 2:
				System.out.println("You can buy the Bronze Plan.");
				break;
			case 1:
				System.out.println("You are eligible for the Free Plan with limited access.");
				break;
			default :
				System.out.println("Invalid Budget");
				break;
                }
                sc.close();
    }
}
