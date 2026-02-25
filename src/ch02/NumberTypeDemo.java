package ch02;

public class NumberTypeDemo {

	public static void main(String[] args) {
		// 소리가 1시간(60 * 60초) 동안 가는 거리
		int mach;
		int distance;
		mach = 340; // 초속 340m double로 int로 명시적(강제) 변환
		distance = 60 * 60 * mach;
		System.out.printf("소리가 1시간(60 * 60초) 동안 가는 거리는 %d 입니다.\n", distance);

		// 반지름이 10.0인 원의 넓이
		final double PI = 3.14;
//		int radius = 10;
		double radius = 10.0; // int가 double로 자동 형변환
		double area = PI * radius * radius;
		System.out.printf("반지름이 10.0인 원의 넓이는 %.2f 입니다.", area);

		long l = (long) 3.14d;
	}

}
