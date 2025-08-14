import java.util.*;

class Real_time_example {
		public static void main(String []args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter the offered package in LPA: ");
			double packageOffered = sc.nextDouble();
			
			if(packageOffered >= 20.0){
				System.out.println("Congratulations! You got a package above 20 LPA. Take the job!");
			}else{
				System.out.println("The package is below 20 LPA.");
				
				System.out.print("Would you prefer a Startup or Masters? (Startup/Masters): ");
				String choice = sc.next();
				
				if(choice.equals("Startup")){
					System.out.println("Great! Explore the startup world and gain hands-on experience.");
				}else if(choice.equals("Masters")){
					System.out.println("Excellent! Pursuing a master's degree will enhance your skills.");
				}else{
					System.out.println("Invalid choice. Please decide between a startup or master's.");
				}
			}
		}
}
