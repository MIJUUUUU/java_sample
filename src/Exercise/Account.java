package Exercise;

public class Account {
	// 비즈니스 도메인의 비즈니스 로직, 룰 정의되어있어야함.
	// 생성자

	public Account(String accountNo, String accountOwner, int balance) {
		this.accountNo = accountNo; // 계좌번호
		this.accountOwner = accountOwner;// 계좌주
		this.balance = balance;// 잔액
	}

	// 필드
	private String accountNo;
	private String accountOwner;
	private int balance;

	// 접근자(모든 변수에 대해서 열어놓고), 설정자(비즈니스 도메인의 로직에 맞게 조정)
	public String getAccountNo() {
		return accountNo;
	}

	public String getAccountOwner() {
		return accountOwner;
	}

	public int getBalance() {
		return balance;
	}

//	public void setBalance(int balance) { //강제로 잔액을 바꾸지 않으니 
//		this.balance = balance;
//	}

	// 메서드(입금, 출금, 조회)
	public void deposit(int money) {// 입금
		// overflow 고려해서 refactoring 할것 ==> 검증 필요
		long total = balance + money;
		if (total <= 2_000_000_000)
			balance = balance + money;
	}

	public void withdraw(int money) { // 출금
		if (balance >= money)
			balance = balance - money;
	}

	public int inquiry() { // 조회
		return balance;

	}
}
