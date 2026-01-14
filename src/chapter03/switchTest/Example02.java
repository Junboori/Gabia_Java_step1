package chapter03.switchTest;

import java.util.Scanner;

public class Example02 {

	public static void main(String[] args) {
		/*
		 * 사용자로부터 요일을 입력받아(1~7) 해당 요일에 어떤 음식을 먹을지 출력하는 프로그램을 작성하세요.
		 * (월요일:떡볶이,화요일:스파게티,------,일요일:초밥)-->여러분이 먹고싶은거 아무거나
		 */

		/*
		 * Scanner scan = new Scanner(System.in);
		 * System.out.println("요일을 입력하세요 (1~7): ");
		 * 
		 * int day = scan.nextInt(); String food;
		 * 
		 * switch (day) { case 1: { food = "떡볶이"; System.out.println("월요일 음식은 " + food +
		 * "입니다"); break; } case 2: { food = "스파게티"; System.out.println("화요일 음식은 " +
		 * food + "입니다"); break; } case 3: { food = "치킨"; System.out.println("수요일 음식은 "
		 * + food + "입니다"); break; } case 4: { food = "피자";
		 * System.out.println("목요일 음식은 " + food + "입니다"); break; } case 5: { food =
		 * "햄버거"; System.out.println("금요일 음식은 " + food + "입니다"); break; } case 6: { food
		 * = "삼겹살"; System.out.println("토요일 음식은 " + food + "입니다"); break; } case 7: {
		 * food = "초밥"; System.out.println("일요일 음식은 " + food + "입니다"); break; } default:
		 * food = "해당 없음"; System.out.println("잘못 입력하셨습니다");
		 */

		Scanner scan = new Scanner(System.in);
		System.out.print("뭐 먹을까요? ");
		String str;
		str = scan.nextLine(); // 요일 입력

		switch (str) {
		case "월요일":
			System.out.println("쌀밥");
			break;
		case "화요일":
			System.out.println("보리밥");
			break;
		case "수요일":
			System.out.println("잡곡밥");
			break;
		case "목요일":
			System.out.println("현미밥");
			break;
		case "금요일":
			System.out.println("전복밥");
			break;
		case "토요일":
			System.out.println("송이밥");
			break;
		case "일요일":
			System.out.println("녹차밥");
			break;
		default:
			System.out.println("잘 못 입력 하셨습니다.");

		}// switch
	}

}
