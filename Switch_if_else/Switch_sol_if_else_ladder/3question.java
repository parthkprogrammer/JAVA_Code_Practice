import java.util.*;
class Long_form_of_cloth_size {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the size (S,XL,XXL,M,L,XS,XXXL): ");
                String size = sc.next();
                
		switch(size) {
                
			case "S":
				System.out.println("Small");
		                break;
			case "XL":
                      		System.out.println("Extra Large");
		                break;
			case "XXL":  
				System.out.println("Double Extra Large");
		                break;
			case "M":
				System.out.println("Medium");
		                break;
			case "L":
				System.out.println("Large");
		                break;
			case "XS":
				System.out.println("Extra Small");
		                break;
			case "XXXL":
				System.out.println("Triple Extra Large");
		                break;
			default :
				System.out.println("Invalid Size");
				break;
                }
		sc.close();
        }
}
