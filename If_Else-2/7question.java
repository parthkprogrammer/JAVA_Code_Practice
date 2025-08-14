import java.util.*;
class profit_loss {
        public static void main(String []args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the selling price : ");
                float selling = sc.nextFloat();

		System.out.println("Enter the cost price : ");
		float cost = sc.nextFloat();

                        if(cost==selling){
                                System.out.println("No profit no loss");
                        }else if(cost>selling){
				float x=cost-selling;
                                System.out.println("Loss of "+x);
			}else if(selling>cost){
				float y=selling-cost;
				System.out.println("Profit of "+y);
			}else{
			}
        }
}
