package ch04;

public class Person {
	// 생성자 (값 초기화)
	// 필드 (캡슐화되어있는 경우에는 접근자와 설정자를 생성해줘야함)
	String name;
	private int age; // 접근지정자 private써서 캡슐화
	private String nationality;

	public String getName() { // 값안주면 문자열은 기본값 Null
		return name;

	}

	public int getAge() { // 값 안주면 정수형은 기본값 0
		return age;
	}

	public Person setName(String name) {
		this.name = name;
		return this;

	}

	public Person setAge(int age) {
		this.age = age;
		return this;

	}

	public String getNationality() {
		return nationality;

	}

	public Person setNationality(String nationality) {
		this.nationality = nationality;
		return this;

	}

	// 메서드
	void sayHello() {
		System.out.println("안녕, 나는 " + nationality + "사람이고, 이름은 " + name + "이고 " + age + "살이야.");
	}

}
