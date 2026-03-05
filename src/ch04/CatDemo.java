package ch04;

public class CatDemo {

	public static void main(String[] args) {
		Cat c1 = new Cat("나비");// 기본생성자 없어서 값 주기
		Cat c2 = c1; // c1의 주소를 바로 할당 copy by reference
		c2 = new Cat("야옹이"); // 이름 바뀌는 순간 불변객체라서 새로 객체 만들수밖에 없음
		Cat c3 = c2;

		System.out.println("c1 고양이의 이름은" + c1.getName());
//		System.out.println("고양이의 이름은" + c2.name);
//		System.out.println("고양이의 이름은" + c3.name);

//		c1.setName("야옹이");// 가변객체 : 변수의 값이 계속 변하는 s
		System.out.println("c2 고양이의 이름은 " + c2.getName()); // 가변객체라 side effect 나타나서
//		System.out.println("고양이의 이름은 " + c2.name);
//		System.out.println("고양이의 이름은 " + c3.name);

		String s1 = "나비";
		String s2 = s1;
		System.out.println("s1 문자열은" + s1);
		System.out.println("s2 문자열은" + s2);

		s1 = "야옹이";
		System.out.println("s1 문자열은" + s1);
		System.out.println("s2 문자열은" + s2);
	}

}
