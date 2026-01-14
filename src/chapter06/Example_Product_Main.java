package chapter06;

public class Example_Product_Main {

	public static void main(String[] args) {

		Example_Product p1 = new Example_Product();
		p1.name = "마우스";
		p1.price = 20000;
		p1.discountRate = 0.05f;
		p1.showInfo();

		System.out.println("--------------------------------");

		Example_Product p2 = new Example_Product("키보드", 50000);
		p2.showInfo();

		System.out.println("--------------------------------");

		Example_Product p3 = new Example_Product("노트북", 1000000, 0.2f);
		p3.showInfo();
	}
}
