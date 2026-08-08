import java.util.Scanner;

public class Distance {

        // Scenario 1

        public static void convert1() {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter Distance in KM: ");
                double KM = sc.nextDouble();
                double M = (KM * 1000);
                System.out.println("Distance in Meter = " + M);
        }

        // Scenario 2

        public static void convert2(double KM) {

                double M = (KM * 1000);
                System.out.println("Distance in Meter = " + M);
        }

        // Scenario 3

        public static double convert3(double KM) {

                return (KM * 1000);
        }
        public static void main(String args[]) {

                convert1();
                convert2(3);

                double ans = convert3(3);
                System.out.println("Distance in meter = " + ans);
        }
}
