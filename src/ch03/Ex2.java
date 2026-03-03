package ch03;

import java.util.Scanner;

public class Ex2 {
	public static void main(String[] args) {
		// 구구단 작성하기
		// 사용자로부터 구구단을 몇단출력할건지 입력받아서 해당 단 구구단 출력
		// 2~ 9단 까지만 출력한다. 그보다 작거나 큰 수 나오면 출력할 수 없다라고 하고 종료한다.
		// 수정 요구사항: 여러번 입력 받아서 입력 받은 단을 출력한다. -1을 입력하면 구구단 출력을 멈춘다.
		// 기술적 요구사항: while 문 이용하여 작성해주세요.

		Scanner in = new Scanner(System.in);
		int dan;

		do {
			System.out.println("구구단 몇단 출력할까요?");
			dan = in.nextInt();

			if (dan == -1)
				break;

			if (dan < 2 || 9 < dan) {
				System.out.println("2~9단까지 입력해주세요.");
			}

			else {
				for (int i = 1; i < 10; i++) {
					System.out.printf("%d * %2d = %d\n", dan, i, dan * i);

				}
			}
		} while (dan != -1);

		System.out.println("프로그램을 종료합니다.");

//		while (true) {
//			System.out.println("구구단 몇단 출력할까요?");
//			dan = in.nextInt();
//
//			if (dan == -1)
//				break;
//
//			if (dan < 2 || 9 < dan) {
//				System.out.println("2~9단까지 입력해주세요.");
//			}
//
//			else {
//				for (int i = 1; i < 10; i++) {
//					System.out.printf("%d * %2d = %d\n", dan, i, dan * i);
//
//				}
//			}
//		}

//		System.out.println("1*1 = 1");
//		System.out.println("1*2 = 2");
//		System.out.println("1*3 = 3");
//		System.out.println("1*4 = 4");
//		System.out.println("1*5 = 5");

	}
}
