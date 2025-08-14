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
		int marks;
                if(total<=100.00 && total>=85.00){
                        marks=1;
                }else if(total<=84.00 && total>=70.00){
                        marks=2;
                }else if(total<=69.00 && total>=60.00){
                        marks=3;
                }else if(total<=59.00 && total>=50.00){
                        marks=4;
                }else{
                        marks=5;
                }

		switch(marks) {
			case 1:
				System.out.println("Grade: First Class with Distinction");
				break;
			case 2:
				System.out.println("Grade: First Class");
				break;
			case 3:
				System.out.println("Grade: Second Class");
				break;
		        case 4:
				System.out.println("Grade: Third Class");
				break;
			case 5:
				System.out.println("Grade: Pass Class");
				break;
			default:
				System.out.println("Invalid marks");
				break;
		}
		sc.close();

        }
}
