package ch04;

public class OOPDemo { // 객체를 만들기위한 설계

	public static void main(String[] args) {
		// 상속 전의 코드는 반복이 있음 ( 변수, 반복문, 메서드, 상속)
		// 상속을 통해 반복을 없애보자. //수정을 부모쪽에만 하면 자식도 같이 수정된다. 즉 유지보수성이 높아졌다.

//		Animal animal = new Animal(); // 객체를 가지고 인스턴스를 만들었음.
//		animal.eat(); // 애니멀 객체를 가지고 있는 eat를 호출
//		animal.move();
//		-> 밑에 Animal에서 가이드만 줬으니까 직접 인스턴스 할 수 x

		Tiger tiger = new Tiger();
		tiger.eat();
		tiger.move();

		Eagle eagle = new Eagle();
		eagle.eat();
		eagle.move();

		Fish fish = new Fish();
		fish.eat();
		fish.move();

	}

}

abstract class Animal { // 상태 (field), 동작 (method)로 이루어짐
						// 가이드
	String name = "Animal";

	void eat() {
		System.out.println(name + "은 먹습니다. ");
	}

// 추상화
	abstract void move();
}

class Tiger extends Animal {
	String name = "호랑이"; // Tiger의 변수, 변수는 오버라이딩의 대상이 아니다. this.name

	@Override // 메서드는 오버라이딩 대상이다.
	void move() { // 위에 Animal클래스 상속받아서 move안에 구현화 적어
//		System.out.println(super.name + "는 움직입니다."); // super.name은 부모이름 Animal
		System.out.println(this.name + "는 달립니다. ");

	}
}

class Eagle extends Animal {
	String name = "독수리";

	@Override
	void move() {
//		System.out.println(super.name + "는 움직입니다."); 
		System.out.println(name + "는 날아갑니다.");

	}
}

class Fish extends Animal {
	String name = "물고기";

	@Override
	void move() {
		System.out.println(name + "는 헤엄칩니다.");

	}

}