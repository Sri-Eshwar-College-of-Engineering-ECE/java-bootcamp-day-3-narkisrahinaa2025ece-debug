public class Car {
	
	String brand;
	String price;
	static String company = "ABC company";

	void display() {
		
		System.out.println("Company: " + company + " | Car brand: " + brand + " | Car price: " + price);
	}

	public static void main(String[] args) {
		Car car1 = new Car();
		car1.brand = "Maruti";
		car1.price = "20laks";
		
		car1.display(); 

		Car car2 = new Car();
		car2.brand = "Renault";
		car2.price = "10laks";
		
		car2.display(); 

		Car car3 = new Car();
		car3.brand = "Audi";
		car3.price = "50laks";
		
		car3.display(); 
	}
}