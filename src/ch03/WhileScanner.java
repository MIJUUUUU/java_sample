package ch03;

import java.util.Scanner;

public class WhileScanner {

	public static void main(String[] args) {
		// while, Scanner, nextLine() 메서드 이용해서 실행
		// 입력된 데이터로 예금, 출금, 조회, 종료 기능 제공하는 코드 작성

		Scanner in = new Scanner(System.in);
		int pick; // 선택번호
		int money;// 예금 금액
		int min; // 출금 금액
		int p_total = 0; // 총 예금액

		while (true) {

			System.out.println("1. 예금 |2. 출금 |3. 잔고조회 |4. 종료");

			System.out.printf("선택 > ");
			pick = Integer.parseInt(in.nextLine()); // 선택 번호

			if (pick == 1) { // 예금액
				System.out.printf("예금액 > ");
				money = Integer.parseInt(in.nextLine());
				p_total += money; // 입력 받은 예금금액 더하기
				System.out.println("");

			}

			else if (pick == 2) {
				System.out.printf("출금액 > ");
				min = Integer.parseInt(in.nextLine());
				p_total -= min; // 입력 받은 금금액 더하기
				System.out.println("");

			}

			else if (pick == 3) {
				System.out.printf("잔고 > %d \n", p_total);
				System.out.println("");

			}

			else if (pick == 4) {
				break;
			}

		}
		System.out.printf("프로그램 종료");
	}

}
