package Exercise;

public class Application {

	public static void main(String[] args) {
		BankApplication b1 = new BankApplication();
		String template = """
				-----------------------------------------------
				1. 계좌생성 | 2. 계좌목록 | 3. 예금 | 4. 출금 | 5.종료
				-----------------------------------------------
				선택 > """;
		String menu = "";
		int money = 0;
		while (true) {
			System.out.print(template);
			menu = BankApplication.in.nextLine();
			if (menu.equals("5"))
				break;

			switch (menu) {
			case "1" -> BankApplication.createAccount();
			case "2" -> BankApplication.aacountInquiry();
			case "3" -> BankApplication.depositProcess();
			case "4" -> BankApplication.withdrawProcess();
			default -> System.out.println("메뉴 확인 바랍니다.");

			}

		}
		System.out.println("프로그램 종료"); // 5프로그램 종료
	}
}
