package chapter03.whileTest;

public class WhileTest02 {

	public static void main(String[] args) {
		int num = 1;
		int sum = 0;
		while (num <= 100) {
			sum += num;
			num++;
		} // while
		System.out.println("1부터 100까지의 합:" + sum);
	}// class
}// main
