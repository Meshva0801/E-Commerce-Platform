package practice;

public class Ecomm {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product[] p1 = new Product[4];
		
		p1[0] = new Electronic(1,"laptop",50000);
		p1[1] = new Clothing(2,"Jeans",2000);
		p1[2] = new Electronic(3,"Mobile",50000);
		p1[3] = new Clothing(4,"T-Shirt",2000);
		
		double totalBill = 0;
		
		for(Product p : p1)
		{
			System.out.println("Product Details");
			p.display();
			
			Tax t = (Tax) p;
			double tax = t.calculateTax();
			double finalPrice = p.price + tax;
			
			System.out.println("Tax:" + tax);
			System.out.println("Final Price:" + finalPrice);
			
			totalBill += finalPrice;
		}
		System.out.println("\nTotal bill amount:" + totalBill);
	}

}
