import java.util.*;
class Traffic_light {
        public static void main(String []args) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the color (green, yellow, red) : ");
                String color = sc.next();
                
		switch(color) {
			case "green" : {
					       System.out.println("Go");
					       break;
			               }
			case "yellow": {
					       System.out.println("Slow");
					       break;
				       }
			case "red":    {
					       System.out.println("Stop");
					       break;
				       }
			default :      {
					       System.out.println("No such color present in traffic lights");
					       break;
			               }
		}
                sc.close();
        }
}
