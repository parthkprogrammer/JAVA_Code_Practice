public class CallByReference {

	public static void main(String args[]) {

		int arr[] = {10,20,30};
		System.out.println(arr[0]);
		test(arr);                          // actual parameter
		System.out.println(arr[0]);

	}

	public static void test(int zrr[]) {        // formal parameter

		System.out.println(zrr[0]);
		arr[0] = 99;
		System.out.println(zrr[0]);

	}
}
