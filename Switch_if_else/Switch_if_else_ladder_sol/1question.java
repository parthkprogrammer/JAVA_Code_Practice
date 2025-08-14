import java.util.*;
class Traffic_light {
	public static void main(String []args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the color (green, yellow, red) : ");
		String color = sc.next();

		if(color.equals("green")){
			System.out.println("Go");
		}else if(color.equals("yellow")){
			System.out.println("Slow");
		}else if(color.equals("red")){
			System.out.println("Stop");
		}else{
			System.out.println("No such color present in traffic lights");
		}
		sc.close();
	}
}
