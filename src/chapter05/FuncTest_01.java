package chapter05;

import javax.swing.JOptionPane;

public class FuncTest_01 {

	//메서드
	//매개변수(int1,int num2)
	public  static void sum(int num1,int num2) {
		int sum=num1+num2;
		System.out.println("두 수의 합:"+sum);
	//------------------------------------------	
	}
	
	public static void main(String[] args) {
		
		int a,b;
		a=Integer.parseInt(JOptionPane.showInputDialog("값1"));
		b=Integer.parseInt(JOptionPane.showInputDialog("값2"));
		
		//int sum=a+b;
		//System.out.println("두 수의 합:"+sum);
		sum(a,b);
		
	}

}
