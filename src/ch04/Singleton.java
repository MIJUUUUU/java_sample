package ch04;

public class Singleton {
	private static Singleton singleton = new Singleton();

	// 외부에서 객체를 생성할 수 없어야한다.(내부에서 생성)
	private Singleton() {

	}

	// 객체에 대한 접근을 허용해줘야한다.
	static Singleton getInstance() {// getInstance로 접근권한 얻기(static 메서드를 만들어라)
		return singleton; // static 메서드에서는 static 변수만 가능

	}

}
