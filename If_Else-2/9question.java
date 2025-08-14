import java.util.*;
class Triplet {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the first number : ");
                int a = sc.nextInt();

                System.out.println("Enter the second number : ");
                int b = sc.nextInt();

		System.out.println("Enter the third number : ");
		int c = sc.nextInt();

                        if((a*a)+(b*b)==(c*c)){
                                System.out.println("Its pythagorean triplet");
                        }else{
				System.out.println("It is not a pythagorean triplet");
			}
	}
}       
