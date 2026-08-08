import java.util.Scanner;

public class Main {

    // Count odd and even digits of one mobile number
    public static void checkMobile(long number, int index) {

        int odd = 0, even = 0;
        long temp = number;

        while (temp > 0) {
            int digit = (int) (temp % 10);

            if (digit % 2 == 0)
                even++;
            else
                odd++;

            temp /= 10;
        }

        System.out.print("Mobile Number " + (index + 1) + " is " + number);

        if (odd == even)
            System.out.println(", it has " + odd + " odd " + even + " even, it is Balanced Number");
        else if (even > odd)
            System.out.println(", it has " + odd + " odd " + even + " even, it is Even Biased Number");
        else
            System.out.println(", it has " + odd + " odd " + even + " even, it is Odd Biased Number");
    }

    // Process the complete array
    public static void display(long[] mobileNumbers) {
        for (int i = 0; i < mobileNumbers.length; i++) {
            checkMobile(mobileNumbers[i], i);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int size = sc.nextInt();

        long[] mobileNumbers = new long[size];

        // Input remains in main
        for (int i = 0; i < size; i++) {
            System.out.print("Enter Mobile Number " + (i + 1) + ": ");
            mobileNumbers[i] = sc.nextLong();
        }

        System.out.println();
        display(mobileNumbers);

        sc.close();
    }
}
