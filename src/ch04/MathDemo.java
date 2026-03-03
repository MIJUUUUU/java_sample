package ch04;

public class MathDemo {

	public static void main(String[] args) {
		System.out.println(Math.PI);
		// -> 그러면 따로 static 선언해주지않았는데 메소드 영역에 잘 들어가있는건
		System.out.println(Math.abs(-10));
	}

}
