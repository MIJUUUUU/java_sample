package exercise08;

public class PersonTest {

	public static void main(String[] args) {
		// 08.기본패키지 - 프로그래밍문제 1-2

		Person p1 = new Person("11111", "홍길동");
		Person p2 = new Person("11111", "손흥민");
		Person p3 = new Person("123456", "손흥민");
		Person p4 = new Person("111111", "손흥민");

		if (p1.equals(p2)) {
			System.out.println("같은 사람이다.");
		} else {
			System.out.println("다른 사람이다.");
		}

		if (p2.equals(p3))

		{
			System.out.println("같은 사람이다.");
		}

		else {
			System.out.println("다른 사람이다.");
		}

	}
}

class Person {
	// 필드
	private String num;
	String name;

	// 생성자
	public Person(String num, String name) {

	}

	// 메서드
	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		else if (obj instanceof Person person) {
			return this.hashCode() == person.hashCode();
		}
		return false;

	}

}
