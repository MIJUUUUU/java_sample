package ch07;

public class AbstractDemo {

	public static void main(String[] args) {

		// Circle1 객체 생성
		Circle1 circle = new Circle1();

		// Triangle 객체 생성
		Triangle triangle = new Triangle();

		// Shape 타입 배열 생성
		// Shape 또는 Shape의 자식 객체만 저장 가능
		Shape[] shapes = new Shape[3];

		shapes[1] = new Circle1(); // Circle1 → Shape 로 업캐스팅 (자동 형변환)

		// Circle1 객체 전달 → Shape 타입으로 업캐스팅되어 전달
		drawShape(circle);

	}

	// Shape 하나로 모든 도형 처리
	static void drawShape(Shape shape) {

		System.out.println("도형을 그립니다.");

		// shape 가 Circle1 객체인지 검사
		if (shape instanceof Circle1 c) {

			c.setRadius(5); // Circle1 전용 메서드
			c.draw(); // Shape 에서 상속받은 메서드
		}

		// 삼각형이라면 밑변과 높이를 설정한 후 삼각형을 그린다.
	}
}

class Shape {

	// 모든 도형이 공통으로 가지는 메서드
	public void draw() {

	}

	// 도형 넓이 메서드
	public void area() {
		System.out.println("도형의 넓이");
	}
}

class Circle1 extends Shape { // Shape의 자식 클래스

	// 필드
	private int radius;

	// 부모의 area() 메서드를 재정의 (오버라이딩)
	@Override
	public void area() {
		System.out.println("원의 넓이");
	}

	public void setRadius(int i) {
		this.radius = i;
	}

	@Override
	public String toString() {
		return "Circle1 [radius=" + radius + "]";
	}
}

class Triangle extends Shape {

	// 필드
	private int base;
	private int height;

	// getter / setter
	public int getBase() {
		return base;
	}

	public void setBase(int base) {
		this.base = base;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	// 부모 메서드 오버라이딩
	@Override
	public void area() {
		System.out.println("삼각형 넓이");
	}

	@Override
	public void draw() {
		System.out.println("원을 그린다.");
	}

}

class Rectangle extends Shape {
	@Override
	public void draw() {
		System.out.println("사각형을 그린다.");
	}

}
