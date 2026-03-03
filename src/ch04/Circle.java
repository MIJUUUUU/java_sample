package ch04;

public class Circle {
	// 추가적 요구사항 - 반지름이 10으로 생성되도록 생성자를 추가해줘 (v 1.0)
	// v2.0 추가 요구사항 - 내가 생성하고 싶은 반지름을 매개변수로 전달하면 그 값을 이용해서 반지름을 생성해줘.

	// 생성자 - 명시적 생성자가 없는 경우에만 컴파일러가 자동으로 기본 생성자를 만듦
//	public Circle() {
//		radius = 10.0; // v1.0
//	}

	public Circle(double radius) {
		if (radius > 0) {
			this.radius = radius;
		}

		else {
			this.radius = 10.0;
		}

	}

	// 필드
	private double radius = 10.0; // 캡슐, 은닉, 인스턴스 변수
	final double PI = 3.14;

	// getter(참조 메서드 (가져오는)), setter (설정 메서드(변경하는)) 생성해줘야함
	public double getRadius() { // 반지름 가져오는 메서드
		return radius;
	}

	public void setRadius(double radius) { // 원래 10이었는데 radius로 변경, r= 매개변수, 지역변
		if (radius > 0) {
			this.radius = radius; // this.radius= 인스턴스
		}
	}// 이 블럭 사라지면 r 변수 사라짐(지역변수)

	// 메서드
	double getArea() { // 넓이 구하는 공식
		return PI * radius * radius;
	}

}
