package exercise;

public class EnumDemo1 {

	public static void main(String[] args) {
		// 문자열과 문자를 매개변수 값으로 가지는 메서드 있다.
		// 문자열 s에 포함된 문자 c개수 반환하도록 메서드 구현하시오.

		System.out.println(countChar("hello", 'L')); // ==> 2
		System.out.println(countChar("hello", 'l')); // ==> 2

	}

	static int countChar(String s, char c) {
		// 문자열과 문자를 매개변수 값으로 가지는 메서드 있다.
		// 문자열 s에 포함된 문자 c개수 반환하도록 메서드 구현하시오.
		// 힌트: String 클래스가 제공하는 charAt() 메서드 이용
		int count = 0;

		for (int i = 0; i < s.length(); i++) {
			if (String.valueOf(s.charAt(i)).equalsIgnoreCase(String.valueOf(c))) {
				count++;
			}

		}
		return count;

	}

}
