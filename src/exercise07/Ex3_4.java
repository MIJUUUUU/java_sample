package exercise07;

import java.util.Arrays;

public class Ex3_4 {

	public static void main(String[] args) {
		// 나이 많은 순으로 출력
		Person[] person = { new Person("박지성", 40, 175, 68), new Person("손흥민", 20, 170, 70),
				new Person("홍길동", 30, 180, 75) };
		Arrays.sort(person);
		System.out.println("실행결과: ");

		for (Person p : person) {

			System.out.println(p);
		}

	}

}

class Person implements Comparable {
	// 필드
	int age;
	int height;
	int weight;
	String name;

	// 생성자
	public Person(String name, int age, int height, int weight) {
		this.age = age;
		this.height = height;
		this.name = name;
		this.weight = weight;

	}

	// 객체의 내용을 출력
	public String toString() {
		return "Person[이름 =\"" + name + "\", 나이=" + age + ", 키=" + height + ", 몸무게=" + weight + "]";
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Person person) {
			return person.age - this.age;
		}
		return -99999;
	}
}
