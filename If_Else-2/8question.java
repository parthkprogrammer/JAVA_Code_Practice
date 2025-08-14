import java.util.*;
class Result {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the marks (Percentage) : ");
                float Percentage = sc.nextFloat();

                        if(Percentage>85.00){
                                System.out.println("Passed : First class with distiction (O grade)");
                        }else if(Percentage<=85.00 && Percentage>75.00){
                                System.out.println("Passed : First class with distinction (A+ grade)");
                        }else if(Percentage<=75.00 && Percentage>65.00){
                                System.out.println("Passed : First class (A grade)");
                        }else if(Percentage<=65 && Percentage>55.00){
                                System.out.println("Passed : Second class (B grade)");
                        }else if(Percentage<=55.00 && Percentage>40.00){
                                System.out.println("Pass");
                        }else{
				System.out.println("Fail");
			}
        }
}
