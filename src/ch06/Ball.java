package ch06;

public class Ball extends Circle { // 자식
	@Override
	public void findArea() { // 부모에게서 받은거 오버라이드, < 이름수정 불가,범위 줄이기 불가 >
		super.findArea(); // 부모객체 참조하는것 = super / 나의 생성자 this()
		System.out.println("넓이는 " + 4 * (3.14 * radius * radius) + "입니다.");
	}

}

class Circle { // 부모클래스
	int radius;

	private void secret() {// 상속불가
		System.out.println("비밀입니다.");
	}

	final void finalMethod() { // 상속불가
	}

	static void staticMethod() {// 상속불가

	}

	public void findRadius() {
		System.out.println("반지름은 " + radius + "입니다.");
	}

	public void findArea() {
		System.out.println("넓이는 " + (3.14 * radius * radius) + "입니다.");
	}
}