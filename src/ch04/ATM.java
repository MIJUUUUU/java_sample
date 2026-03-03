package ch04;

public class ATM {
	// 생성자는 대부분 public붙음
	// 매개변수 아무것도 없는 생성자 -> 기본 생성자(defalut 생성자)는 컴파일러가 자동으로 코드 생성해줌.

	public ATM() { // 인스턴스 변수의 값을 원하는 값으로 초기화
		location = "오리역";
		managedBy = "연구원";

	}

	public String location; // null 로 초기화(객체생성시)
	public String managedBy;// null 로 초기화(객체 생성시)

	public void identifies() {
		System.out.println(location);

	}

	public void transctions() {

	}

}
