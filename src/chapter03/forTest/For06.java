package chapter03.forTest;

public class For06 {

	public static void main(String[] args) {
		//1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요.
		//#1
		
		/*int sum=0;
		for(int 1=0;i<=100/3; i++){
			sum+=3;
			}
			*/
		int sum = 0;
		for(int i = 1; i<=100; i++) {
			if (i%3 == 0) {
				sum += i;
				System.out.print(i + " ");
			}
		}
		System.out.println("\n 3의 배수의 합 : " + sum);

		
	}// main

}// class

	
