import java.util.*;
class Product {
	String productName;
        double price;
        int quantity;
	
	Product(String productName,double price,int quantity) {
		this.productName = productName;
                this.price = price;
                this.quantity = quantity;
	}
	void ProductDetails() {
		System.out.println("Product Bill");
		System.out.println("Product Name: " + productName);
                System.out.println("Price per Unit: Rs" + price);
                System.out.println("Quantity: " + quantity);
		double totalcost = price * quantity;
                System.out.println("Total Cost: Rs" + totalcost);
	}
}
class ShoppingCart {
    public static void main(String[] args) {
	    
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            
	    System.out.print("Enter Price per Unit: Rs");
            double price = sc.nextDouble();

	    System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();
	    
	    Product obj = new Product(name,price,quantity);
	    obj.ProductDetails();
    }
}
