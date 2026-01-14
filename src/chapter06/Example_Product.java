package chapter06;

public class Example_Product {

	

	    String name;
	    int price;
	    float discountRate;

	    
	    public Example_Product() {
	        this.discountRate = 0.0f; 
	    }

	    
	    public Example_Product(String name, int price) {
	        this.name = name;
	        this.price = price;
	        this.discountRate = 0.1f;
	    }

	   
	    public Example_Product(String name, int price, float discountRate) {
	        this.name = name;
	        this.price = price;
	        this.discountRate = discountRate;
	    }

	 
	    public void showInfo() {
	        int discountPrice = (int)(price * discountRate);
	        int finalPrice = price - discountPrice;

	        System.out.println("상품명: " + name);
	        System.out.println("가격: " + price + "원");
	        System.out.println("할인율: " + (discountRate * 100) + "%");
	        System.out.println("할인금액: " + discountPrice + "원");
	        System.out.println("최종가격: " + finalPrice + "원");
	    }
	}



