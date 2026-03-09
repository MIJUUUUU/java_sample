package exercise06;

public class ClassParent {

	public static void main(String[] args) {
		// 06상속 - 프로그래밍 문제 4
		Parent p = new Child(); // 업캐스팅
		System.out.println(p.name);
		p.print();
	}

}

class Parent {
	// 필드
	String name = "영조";

	// 메서드
	void print() {
		System.out.println("영조 입니다. ");

	}
}

class Child extends Parent {
	// 필드
	String name = "사도세자"; // 이값은 오버라이드 되지않음.

	// 메서드
	@Override
	void print() {
		System.out.println("사도세자 입니다. ");
	}
}