package ch05;

public class StringPoolDemo {

	public static void main(String[] args) {
		// --------------------자바가 최적화 하기 전

		String str1 = new String("hello"); // 힙 주소에 값이 hello로 초기화
		String str2 = new String("hello");

		str1 = str2; // str1도 str2의 주소를 가리킴.

		str2 = "hello2";

		System.out.println(str1 == str2); // ==주소비교
		System.out.println(str1.equals(str2)); // euqals는 값 비교
		System.out.println(str1); // str2의 주소를 가리키고있는데 왜 hello2아닐까? -> string은 불변객체로 만들어져있기때문
		System.out.println(str2); // ==주소비교

		// --------------------자바가 최적화 한 후
		String s1 = "hello"; // 내부적으로는 힙 영역 별도의 공간에 String만 상수처럼 담아놓는 String pool에
		String s2 = "hello";

		System.out.println(s1 == s2);
		System.out.println(str1.equals(s2));

	}

}
