package ch04;

public class Cat { // 가변객체 -> 불변객체
	// 생성자
	public Cat(String name) {
		this.name = name;// 생성할때만 값이 바뀌도록
	}

	// 변수
	private final String name; // 값이 변하는걸 의미. private으로 은닉시키지않았음
	// 접근자, 설정자

	public String getName() {
		return name;
	}

//	public void setName(String name) {
//		this.name = name;
//	}

}
