package practice;

public  class Electronic extends Product implements Tax {

	public Electronic(int id, String name, double price) {
		super(id, name, price);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calculateTax() {
		// TODO Auto-generated method stub
		return price * 0.18;
	}
	public void display()
	{
		super.display();
		System.out.println("GST :" + calculateTax());
		System.out.println("Final Price :" + calculateTax());
	}
}
