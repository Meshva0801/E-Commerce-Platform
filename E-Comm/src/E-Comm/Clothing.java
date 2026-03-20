package practice;

public class Clothing extends Product implements Tax {

	public Clothing(int id, String name, double price) {
		super(id, name, price);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calculateTax() {
		// TODO Auto-generated method stub
		return price * 0.05;
	}
	public void display()
	{
		super.display();
		System.out.println("GST :" + calculateTax());
		System.out.println("Final Price :" + calculateTax());
	}
	
}
