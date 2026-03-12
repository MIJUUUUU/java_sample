package exercise08;

import java.util.Random;

public class DiceTest {

	public static void main(String[] args) {
		// 08. 기본패키지 - 프로그래밍 문제 4
		System.out.println(new Dice().roll());

	}

}

class Dice {
	public Dice() {

	}

	int num;

	int roll() {
		Random random = new Random();
		return random.nextInt(1, 7);
	}

}
