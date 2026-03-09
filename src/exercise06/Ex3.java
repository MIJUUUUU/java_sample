package exercise06;

public class Ex3 {

	public static void main(String[] args) {

		// Person 타입 배열 생성
		// 배열에는 Person 또는 Person의 자식 객체가 들어갈 수 있음 (업캐스팅)
		Person[] persons = new Person[3];

		// Person 객체 생성
		persons[0] = new Person(22, "길동이");

		// Student 객체 생성
		// Student → Person 으로 자동 형변환 (업캐스팅)
		persons[1] = new Student(23, "황진이", "100");

		// ForeignStudent 객체 생성
		// ForeignStudent → Student → Person 으로 업캐스팅
		persons[2] = new ForeignStudent(24, "John", "200", "USA");

		// for-each문으로 배열에 있는 객체 하나씩 꺼냄
		for (Person p : persons) {

			// p 타입은 Person 이지만
			// 실제 객체는 Person / Student / ForeignStudent
			// 그래서 각 객체의 show()가 실행됨 (오버라이딩 + 다형성)
			p.show();
		}
	}
}

// 부모 클래스
class Person {

	// 필드 (사람의 기본 정보)
	private int age;
	private String name;

	// 생성자
	// 객체 생성 시 나이와 이름을 초기화
	public Person(int age, String name) {
		this.age = age;
		this.name = name;
	}

	// 나이 반환 메서드
	public int getAge() {
		return age;
	}

	// 이름 반환 메서드
	public String getName() {
		return name;
	}

	// 사람 정보 출력 메서드
	public void show() {
		System.out.println("사람[이름: " + name + ", 나이: " + age + "]");
	}
}

// Student 클래스 (Person 을 상속)
class Student extends Person {

	// 학생만 가지고 있는 필드
	private String studentNo;

	// 생성자
	public Student(int age, String name, String studentNo) {

		// 부모(Person)의 생성자 호출
		super(age, name);

		// 학생의 학번 초기화
		this.studentNo = studentNo;
	}

	// 학번 반환 메서드
	public String getStudentNo() {
		return studentNo;
	}

	// 부모의 show() 메서드를 재정의 (오버라이딩)
	@Override
	public void show() {

		// 부모의 name, age는 private 이라 직접 접근 못함
		// 그래서 getter 사용
		System.out.println("학생[이름: " + getName() + ", 나이: " + getAge() + ", 학번: " + studentNo + "]");
	}
}

// ForeignStudent 클래스 (Student 상속)
class ForeignStudent extends Student {

	// 외국학생만 가지고 있는 필드
	private String nationality;

	// 생성자
	public ForeignStudent(int age, String name, String studentNo, String nationality) {

		// Student 생성자 호출
		super(age, name, studentNo);

		// 국적 초기화
		this.nationality = nationality;
	}

	// show() 메서드 재정의
	@Override
	public void show() {

		// 부모(Student)의 getter 사용
		System.out.println("외국학생[이름: " + getName() + ", 나이: " + getAge() + ", 학번: " + getStudentNo() + ", 국적: "
				+ nationality + "]");
	}
}