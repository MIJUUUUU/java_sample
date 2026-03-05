package ch04;

public class Circle3 {

	String color;
	double radius;

	// 생성자 오버로딩
	public Circle3() {
		this("red", 1.0);
//		color = "red";
//		radius = 1.0;
	}

	public Circle3(String color, double radius) { // 매개변수 두개
		this.color = color;
		this.radius = radius;

	}

	public Circle3(String color) {
		this(color, 1.0); // 생성자 먼저 만들어야함
		this.color = "blue";
//		this.color = color;
//		this.radius = 1.0;
	}

	public Circle3(double radius) {
		this("red", radius);
//		this.color = "red";
//		this.radius = radius;
	}

	void printInfo() {
		System.out.printf("원의 색깔은 %s, 반지름은 %.1f\n", color, radius);
	}

}
