import java.util.Scanner;

public class Hours {

        // Scenario 1

        public static void convert1() {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter Time in Hours: ");
                double H = sc.nextDouble();
                double M = (H * 60);
                System.out.println("Time in Minutes = " + M);
        }

        // Scenario 2

        public static void convert2(double H) {

                double M = (H * 60);
                System.out.println("Time in Minutes = " + M);
        }

        // Scenario 3

        public static double convert3(double H) {

                return (H * 60);
        }
        public static void main(String args[]) {

                convert1();
                convert2(3);

                double ans = convert3(3);
                System.out.println("Time in Minutes = " + ans);
        }
}
