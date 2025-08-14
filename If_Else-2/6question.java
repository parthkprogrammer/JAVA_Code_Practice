import java.util.*;
class Voter {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the Age : ");
                float age = sc.nextFloat();

                        if(age>0 && age>=18){
					System.out.println("Valid age for voting");
                        }else{
                                System.out.println("Invalid age");
                        }
        }
}
