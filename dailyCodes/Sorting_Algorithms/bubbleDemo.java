import java.util.*;

public class bubbleDemo {

        private static int[] bubbleSort(int [] arr) {

                for(int i = 0; i < arr.length; i++) {
                        int temp = 0;

                        for(int j = i; j < arr.length-1-i; j++) {
                                if(arr[j] > arr[j+1]) {
                                        temp = arr[j];
                                        arr[j] = arr[j+1];
                                        arr[j+1] = temp;
                                }
                        }
                }
                return arr;
        }


        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter The Array Size");
                int size = sc.nextInt();

                int arr[] = new int[size];
                System.out.println("Enter The Array Elements");

                for(int i = 0; i < size; i++) {
                        arr[i] = sc.nextInt();
                }

                System.out.println("Sorted Array Using Selection Sorting Algorithms");
                int[] result = bubbleSort(arr);
                System.out.println("Sorted Array:");
                for(int i = 0; i < result.length; i++) {
                        System.out.print(result[i] + " ");
                }
        }
}
