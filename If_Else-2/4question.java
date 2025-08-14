import java.util.*;
class Career {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the marks (Percentage) : ");
                float Percentage = sc.nextFloat();

                        if(Percentage>85.00){
                                System.out.println("Medical");
                        }else if(Percentage<=85.00 && Percentage>75.00){
				System.out.println("Engineering");
                        }else if(Percentage<=75.00 && Percentage>65.00){
				System.out.println("Pharmacy");
			}else if(Percentage<=65 && Percentage>55.00){
				System.out.println("Agri");
			}else{
				System.out.println("Farmer");
			}
        }
}
