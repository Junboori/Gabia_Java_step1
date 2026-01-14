package chapter03.forTest;

public class For10 {

	public static void main(String[] args) {

		/*
		 * System.out.println("=== 전사 ==="); int warriorTotal = 0;
		 * 
		 * for (int level = 1; level <= 4; level++) { int gold = level * 1000;
		 * warriorTotal += gold; System.out.println("레벨 " + level + " → " + (level + 1)
		 * + ": " + gold + "골드, 누적: " + warriorTotal + "골드"); }
		 * System.out.println("전사 총 획득 골드: " + warriorTotal + "골드\n");
		 * 
		 * 
		 * System.out.println("=== 마법사 ==="); int mageTotal = 0;
		 * 
		 * for (int level = 1; level <= 4; level++) { int gold = level * 1500; mageTotal
		 * += gold; System.out.println("레벨 " + level + " → " + (level + 1) + ": " + gold
		 * + "골드, 누적: " + mageTotal + "골드"); } System.out.println("마법사 총 획득 골드: " +
		 * mageTotal + "골드\n");
		 * 
		 * 
		 * System.out.println("=== 궁수 ==="); int archerTotal = 0;
		 * 
		 * for (int level = 1; level <= 4; level++) { int gold = level * 1200;
		 * archerTotal += gold; System.out.println("레벨 " + level + " → " + (level + 1) +
		 * ": " + gold + "골드, 누적: " + archerTotal + "골드"); }
		 * System.out.println("궁수 총 획득 골드: " + archerTotal + "골드\n");
		 * 
		 * 
		 * System.out.println("게임 끝! 모험을 즐기세요!"); }
		 * 
		 * }
		 */
		for (int character = 1; character <= 3; character++) {

			String name = "";
			int baseGold = 0;

			// 캐릭터 종류 결정
			if (character == 1) {
				name = "전사";
				baseGold = 1000;
			} else if (character == 2) {
				name = "마법사";
				baseGold = 1500;
			} else {
				name = "궁수";
				baseGold = 1200;
			}

			System.out.println("=== " + name + " ===");

			int totalGold = 0; // 누적 골드

			// 레벨 1 → 5까지 레벨업
			for (int level = 1; level < 5; level++) {
				int reward = baseGold * level; // 레벨업 보상
				totalGold += reward; // 누적

				System.out.println("레벨 " + level + " → " + (level + 1) + ": " + reward + "골드, 누적: " + totalGold + "골드");
			}

			System.out.println(name + " 총 획득 골드: " + totalGold + "골드");
			System.out.println();
		}

		System.out.println("게임 끝! 모험을 즐기세요!");
	}
}
