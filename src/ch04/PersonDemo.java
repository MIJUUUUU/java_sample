package ch04;

public class PersonDemo {

	public static void main(String[] args) {
		// 생성자 안 만들어도 기본생성자 만들어짐
		Person person = new Person(); // 객체생성
		System.out.println(person.getName() + ":" + person.getAge());
		person.setNationality("대한민국").setName("민국").setAge(20).sayHello();

	}

}
