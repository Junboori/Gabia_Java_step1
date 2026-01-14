package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int num = 0, cnt = 0, sum = 0;
		double avg;

		while (true) {
			System.out.print("숫자를 입력하세요(Stop->0): ");
			num = scan.nextInt();

			if (num == 0) {
				break;
			}

			cnt++;
			sum += num;
		}

		if (cnt != 0) {   //agv=(double)sum/cnt;
			//System.out.println("입력된 숫자의 개수: " + cnt+"\n");
			//System.out.println("입력된 숫자의 개수: " + sum+"\n");
			//System.out.println("입력된 숫자의 개수: " + avg+"\n");
			avg = (double) sum / cnt;
		} else {
			avg = 0;
		}

		System.out.print("입력된 숫자의 개수: " + cnt);
		System.out.print("총합: " + sum);
		System.out.printf("평균: %.3f ",avg);

	}

}
