package ch06;

public class UpcastingDemo {

	public static void main(String[] args) {

		// Circle1 객체 생성
		Circle1 circles = new Circle1();

		// Triangle 객체 생성
		Triangle triangle = new Triangle();

		// Shape 타입 배열 생성
		// Shape 또는 Shape의 자식 객체만 저장 가능
		Shape[] shapes = new Shape[3];

		shapes[0] = new Shape(); // Shape 객체 저장
		shapes[1] = new Circle1(); // Circle1 → Shape 로 업캐스팅 (자동 형변환)
		shapes[2] = new Triangle(); // Triangle → Shape 로 업캐스팅

		// 배열에 있는 Shape 객체들을 하나씩 꺼냄
		for (Shape shape : shapes) {

			// shape 타입은 Shape지만
			// 실제 객체는 Shape / Circle1 / Triangle 중 하나

			shape.area();
			// 실제 객체의 area()가 실행됨 (오버라이딩 + 동적 바인딩)
		}

		// Circle1 객체 전달 → Shape 타입으로 업캐스팅되어 전달
		drawShape(circles);

		// Triangle 객체 전달 → Shape 타입으로 업캐스팅되어 전달
		drawShape(triangle);

	}

	// 만약 이렇게 만들면 메서드가 계속 늘어남 (오버로딩 증가)
//	static void drawShape(Circle1 circle) {
//		System.out.println("원을 그립니다.");
//	}
//
//	static void drawShape(Triangle triangle) {
//		System.out.println("삼각형을 그립니다.");
//	}

	// Shape 하나로 모든 도형 처리
	static void drawShape(Shape shape) {

		System.out.println("도형을 그립니다.");

		// shape가 Circle1 객체인지 검사
		if (shape instanceof Circle1 c) {

			c.setRadius(5); // Circle1 전용 메서드
			c.draw(); // Shape에서 상속받은 메서드
		}

		// shape가 Triangle 객체인지 검사
		else if (shape instanceof Triangle t) {

			t.setBase(5);
			t.setHeight(10); // 높이
			t.draw();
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
}