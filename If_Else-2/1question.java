import java.util.*;
class Range {
        public static void main(String []args) {

                Scanner sc = new Scanner(System.in);
                System.out.print("Enter an number: ");
                int num = sc.nextInt();

                if(1<=num && num<=1000){
                        System.out.println(num+" is in the range 1 to 1000");
                }else{
                        System.out.println(num+" is not in the range 1 to 1000");
                }
        }
}
