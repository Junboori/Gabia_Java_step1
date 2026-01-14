package chapter03.ifTest;

public class If_01 {

	public static void main(String[] args) {

		// 삼항연산자

		// String str = age >= 8 ? "학교에 다닙니다." : "학교를 다니지 않습니다.";

		// #1 else
		// if 문으로 변환
		int age = 5;
		if (age >= 8) {
			System.out.println("학교에 다닙니다");
		}
		System.out.println("학교를 다니지 않습니다.");
		System.out.println("----------------------------");

		// if문은 삼항연산자보다 조건, 수행문, 중접 등이 복잡할 때 주로 쓰임 /인공지능에선 간단한 건 삼항연산자를 쓰는 경우가 많음

		// #2 if else
		int age2 = 10;
		if (age >= 8) {
			System.out.println("학교에 다닙니다");
		} else {// 그밖에
			System.out.println("학교를 다니지 않습니다.");
		}

	}

}
