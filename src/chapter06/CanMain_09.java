package chapter06;

import java.util.Scanner;

public class CanMain_09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		int money = 0;
		// 음료준비

		Vending ven = new Vending();
		// 음료준비 완료
		ven.init();
		// 돈투입
		System.out.println("돈을 넣어주세요:");
		money=Integer.parseInt(scan.nextLine()); 
       
		//사용가능한 음료만 출력
		ven.showCans(money);
		System.out.println("===========");
		
		// 선택한 음료 선택
        System.out.print("음료를 선택하세요: ");
        String select = scan.next();

        // 음료 출력(구매)
        ven.outCan(select);

        scan.close();

	}

}

