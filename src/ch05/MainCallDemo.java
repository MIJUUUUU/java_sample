package ch05;

public class MainCallDemo {

	public static void main(String[] args) {
		String[] abc = { "A", "B", "C" }; // 원소 세개있는 배열
		MainArgsDemo.main(null); // 얘도 static 변수라서 클래스 안만들고 사용 가능

		MainArgsDemo.main(abc);

	}

}
