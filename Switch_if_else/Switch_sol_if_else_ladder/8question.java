import java.util.*;
class Check_number {
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter first number : ");
                int num1 = sc.nextInt();
                System.out.print("Enter second number : ");
                int num2 = sc.nextInt();

                if(num1<0 || num2<0){
                        System.out.println("“Sorry negative numbers not allowed”.");
                        return;
                }
                        int result = num1*num2;
                        System.out.println("The product of "+num1+" and "+num2+" is : "+result);

                switch(result%2) {
                        case 0:
                                System.out.println("The calculated number is Even.");
                                break;
                        case 1:
                                System.out.println("The calculated number is Odd.");
                                break;
                        default :
                                 System.out.println("Invalid");
                                 break;
                }
                sc.close();
        }
}
