package chapter06;

import java.util.Scanner;

import java.util.Random;


public class UpDown {

	private int answer;
	private int count;
	private String result="False";
	
	// 생성자 (랜덤 정답 생성)
	public UpDown() {
		Random r = new Random();
		answer = r.nextInt(50)+1; 
		count = 0;
	}

	// 게임 실행 메서드
	public void play() {
		Scanner scan = new Scanner(System.in);
		int input;

		do {
			System.out.print("1~50 사이 숫자 맞춰보세요: ");
			input = scan.nextInt();
			count++;

			if (input > answer) {
				System.out.println("DOWN!");
			} else if (input < answer) {
				System.out.println("UP!");
			}

		} while (input != answer);

		System.out.println(count + "회 만에 정답!!");
	}

	public String check(int select) {
		// TODO Auto-generated method stub
		return null;
	}
}
