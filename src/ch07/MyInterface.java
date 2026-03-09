package ch07;

public interface MyInterface { // 규칙 설계도
	// 상수
	int MAX = 10;// public static final int MAX = 10; // 객체를 만들지않고도 가져다 쓸 수있는 static
	int MIN = 1;// public static final

// abstract 메서드
	void sayHello();

	void sayHi();

	default void talk() {// 표준의 변경 - v1

	}

	default void sing() {// 표준의 변경 - v2

	}
}

class MyClass implements MyInterface { // 구현

	@Override
	public void sayHello() {
		System.out.println("hello");// TODO Auto-generated method stub

	}

	@Override
	public void sayHi() {
		System.out.println("hi");// TODO Auto-generated method stub

	}

}

class YourClass implements MyInterface {

	public void sayHello() {
		System.out.println("hello");// TODO Auto-generated method stub

	}

	public void sayHi() {
		System.out.println("hi");// TODO Auto-generated method stub

	}

	public void talk() {
		System.out.println("talk");
	}
}
