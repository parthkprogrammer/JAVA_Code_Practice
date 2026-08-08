import java.util.Scanner;

public class minutesSeconds {

        // Scenario 1

        public static void convert1() {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter Time in Hours: ");
                int H = sc.nextInt();

		System.out.print("Enter Time in Minutes: ");
                int M = sc.nextInt();
 
                int S = (H * 3600) + (M * 60);;
                System.out.println("Time in Seconds = " + S);
        }

        // Scenario 2

        public static void convert2(int H, int M) {
                
                int S = (H * 3600) + (M * 60);
                System.out.println("Time in Seconds = " + S);
        }

        // Scenario 3

        public static int convert3(int H, int M) {
                
                return (H * 3600) + (M * 60);
        }
        public static void main(String args[]) {

                convert1();
                convert2(3,20);

                int ans = convert3(3,20);
                System.out.println("Time in Seconds = " + ans);
        }
}
