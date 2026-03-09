package exercise;

import java.util.Arrays;

public class MathDemo {

	public static void main(String[] args) {
		// 05장 가위바위보 게임
		// 힌트: Math.random() 을 활용

		String[] name = { "가위", "바위", "보" };
		System.out.println(name);
		System.out.println(Arrays.toString(name));
		int index;
		for (int i = 0; i < 10; i++) {
			index = (int) (Math.random() * 3);
			System.out.println(name[index]);
		}
	}

}
