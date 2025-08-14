import java.util.*;
class Long_form_of_cloth_size {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the size (S,XL,XXL,M,L,XS,XXXL) : ");
                String size = sc.next();

                if(size.equals("S")){
                        System.out.println("Small");
                }else if(size.equals("XL")){
                        System.out.println("Extra Large");
                }else if(size.equals("XXL")){
                        System.out.println("Double Extra Large");
                }else if(size.equals("M")){
                        System.out.println("Medium");
                }else if(size.equals("L")){
                        System.out.println("Large");
                }else if(size.equals("XS")){
                        System.out.println("Extra Small");
                }else if(size.equals("XXXL")){
                        System.out.println("Triple Extra Large");
		}else{
                        System.out.println("Invalid Size");
                }
        }
}
