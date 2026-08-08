public class countBinary {

	public static void main(String args[]) {

		int arr[] = new int[]{0,1,1,0,1,0,0,1,1,0};
                
		int count = 0;

		for(int i = 0; i < arr.length; i++) {
			count += arr[i];
		}

		System.out.println(count);
	}
}
