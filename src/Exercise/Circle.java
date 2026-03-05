package Exercise;

public class Circle {
	// 예제 : Circle instance를 만들때마다 빨간색의 크기가 100인 circle이 1개 생성되었습니다.
	// 노란색의 크기가 50인 circle 2개 생성되었습니다.를 출력하는 클래스를 작성하시오.

	// 필드
	double radius;
	String color;
	static int numOfCircles; // 애는 메서드에서 한번 초기화
	int numCircle; // 이 인스턴스 변수는 객체 호출될때마다 초기

	// 생성자
	public Circle(String color, double radius) { // 초기화 시켜줄 변수들 매개변수에 넣
		this.radius = radius;
		this.color = color;
		numCircle++;
		numOfCircles++;

	}

	// 메서드
	void printInfo() {
		System.out.printf("%s, 크기가 %.1f인 공이 %d개(%d) 생성되었습니다.\n", color, radius, numOfCircles, numCircle);
	}

}
