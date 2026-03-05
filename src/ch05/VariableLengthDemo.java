package ch05;

public class VariableLengthDemo {

	public static void main(String[] args) {
		// for~ each, 가변개수인자 예시

		change(1, "a"); // 같은 가변 개수 인자가 와야함
		change(20, "a", "b");
		change(30, "a", "b", "c");
		change(40, "a", "b", "c", "d");
		change(50, "a", "b", "c", "d", "e");
		change(60, "a", "b", "c", "d", "e", "f");

	}

	public static void change(int i, String... s1) {
		for (String s : s1) {
			System.out.print(s + " ");
		}
		System.out.println();

	}
//
//	public static void change(String s1, String s2) {
//
//	}
//
//	public static void change(String s1, String s2, String s3, String s4) {
//
//	}

}
