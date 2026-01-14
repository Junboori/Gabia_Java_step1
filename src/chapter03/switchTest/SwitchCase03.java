package chapter03.switchTest;

import java.util.Scanner;

public class SwitchCase03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int month;
		int day;

		Scanner scan = new Scanner(System.in);
		System.err.println("월을 입력하세요(1~12):");
		month = scan.nextInt();

		switch (month) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12: {
			day = 31;
			System.err.println(month + "월은" + day + "일 까지 있습니다");
			break;
		}
		case 2: {
			day = 28;
			System.err.println(month + "월은" + day + "일 까지 있습니다");
			break;
		}
		case 4:
		case 6:
		case 9:
		case 11: {
			day = 30;
			System.err.println(month + "월은" + day + "일 까지 있습니다");
			break;

		}
		default: {
			day = 0;
			System.err.println(month + "존재하지 않는 달입니다.");
		}
		}// switch

	}

}
