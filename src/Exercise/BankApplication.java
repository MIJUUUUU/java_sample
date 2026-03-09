package exercise;

import java.util.Scanner;

public class BankApplication {
	static Scanner in = new Scanner(System.in);
	static Account[] accounts = new Account[100];
	static int count = 0;
	static int money = 0;
	Account newAccount;

	// 메서드
	static void createAccount() { // 1 계좌생성
		System.out.println("---------------");
		System.out.println("계좌생성");
		System.out.println("---------------");

		System.out.print("계좌번호: ");
		String accountNo = in.nextLine();// 계좌번호 입력

		System.out.print("계좌주: ");
		String accountOwner = in.nextLine(); // 계좌주 입력

		System.out.print("초기 입금액: ");
		int balance = Integer.parseInt(in.nextLine()); // 초기 입금액 입력

		Account newAccount = new Account(accountNo, accountOwner, balance);
		accounts[count] = newAccount;
		count++;

		System.out.println("결과: 계좌가 생성되었습니다.\n");
	}

	static void aacountInquiry() {// 2 계좌목록
		System.out.println("---------------");
		System.out.println("계좌목록");

		for (int i = 0; i < count; i++) {
			Account account = accounts[i]; // accounts에 저장된 계좌목록 출력
			System.out.print(account.getAccountNo() + " " + account.getAccountOwner() + " " + account.getBalance());
			System.out.println("");

		}

	}

	static void depositProcess() { // 3 예금
		System.out.println("---------------");
		System.out.println("예금");
		System.out.println("---------------");

		System.out.println("계좌번호: ");
		String accountNo = in.nextLine();// 계좌번호 입력

		System.out.println("예금액: ");
		money = Integer.parseInt(in.nextLine());

		for (int i = 0; i < count; i++) {
			Account account = accounts[i]; // accounts에 저장된 계좌목록 출력
			if (account.getAccountNo().equals(accountNo)) {
				account.deposit(money);
				System.out.println("예금이 완료되었습니다.");
			}

		}
	}

	static void withdrawProcess() { // 4 출금
		System.out.println("---------------");
		System.out.println("출금");
		System.out.println("---------------");

		System.out.print("계좌번호: ");
		String accountNo = in.nextLine();

		money = Integer.parseInt(in.nextLine());

		for (int i = 0; i < count; i++) {
			Account account = accounts[i]; // accounts에 저장된 계좌목록 출력
			if (account.getAccountNo().equals(accountNo)) {
				account.withdraw(money);
				System.out.println("출금이 성공되었습니다.");
			}

		}

	}

}
