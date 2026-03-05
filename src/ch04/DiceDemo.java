package ch04;

import java.util.Scanner;

public class DiceDemo {

	public static void main(String[] args) {
		// Math.random 메서드를 이용해서 주사위(1-6사이) 값을 출력하는 게임
		// 사용자로부터 주사위를 몇번 돌릴지 물어보고 여러 번 반복해서 게임하
		Scanner in = new Scanner(System.in);

		while (true) {
			System.out.println("주사위 몇번 돌릴거야? 0 입력하면 종료");
			int num = in.nextInt();
			Dice dice = new Dice();

			for (int i = 1; i <= num; i++) {
				System.out.printf("%2d번째: ", i);
				dice.roll();// 결과: 1부터 6사이의 값이 랜덤하게 출력
			}

			if (num == 0) {
				break;
			}
			System.out.println("");

		}
		System.out.println("프로그램 종료");
		System.out.println("");

	}

}

class Dice {
	public void roll() {
		System.out.println((int) (Math.random() * 6) + 1);
	}
}
