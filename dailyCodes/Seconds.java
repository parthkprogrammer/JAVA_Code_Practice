import java.util.Scanner;

public class Seconds {

        // Scenario 1

        public static void convert1() {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter Time in Hours: ");
                double H = sc.nextDouble();
                double S = (H * 60 * 60);
                System.out.println("Time in Seconds = " + S);
        }

        // Scenario 2

        public static void convert2(double H) {

                double S = (H * 60 * 60);
                System.out.println("Time in Seconds = " + S);
        }

        // Scenario 3

        public static double convert3(double H) {

                return (H * 60 * 60);
        }
        public static void main(String args[]) {

                convert1();
                convert2(3);

                double ans = convert3(3);
                System.out.println("Time in Seconds = " + ans);
        }
}
