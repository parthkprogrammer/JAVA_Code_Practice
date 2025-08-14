import java.util.*;
class Remarks {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the grades (O,A,B,C,D,F) : ");
		char grade = sc.next().charAt(0);

		if(grade=='O'){
			System.out.println("Outstanding");
		}else if(grade=='A'){
			System.out.println("Excellent");
		}else if(grade=='B'){
                        System.out.println("Very Good");
		}else if(grade=='C'){
                        System.out.println("Good");
		}else if(grade=='D'){
                        System.out.println("Pass");
		}else if(grade=='F'){
			System.out.println("Fail");
		}else{
                        System.out.println("Invalid Grade");
		}
	}
}
