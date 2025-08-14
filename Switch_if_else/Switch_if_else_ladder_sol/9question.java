import java.util.*;
class Result {
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

		System.out.println("Enter subjects marks out of 100 : ");
		System.out.println("For Marathi->");
		int s1 = sc.nextInt();
		System.out.println("For English->");
		int s2 = sc.nextInt();
		System.out.println("For Science->");
		int s3 = sc.nextInt();
		System.out.println("For Mathematics->");
		int s4 = sc.nextInt();
		System.out.println("For History->");
		int s5 = sc.nextInt();

		double total=0.0;

                if(s1<35 || s2<35 || s3<35 || s4<35 || s5<35){
                        System.out.println("“You failed the exam”.");
			return;
                }else{
                        int Marks_total = s1+s2+s3+s4+s5;
			total = (double)Marks_total/5;
			System.out.println("Total Marks(/500): " + Marks_total);
			System.out.println("Percentage: " + total + "%");
                }
		if(total>=85.00){
			System.out.println("Grade: First Class with Distinction");
                }else if(total>=70.00){
                        System.out.println("Grade: First Class");
                }else if(total>=60.00) {
                        System.out.println("Grade: Second Class");
                }else if(total>=50.00){
                        System.out.println("Grade: Third Class");
                }else{
                        System.out.println("Grade: Pass Class");
		}
        }
}
