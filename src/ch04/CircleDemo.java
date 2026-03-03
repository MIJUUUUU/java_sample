package ch04;

public class CircleDemo {

	public static void main(String[] args) {
		Circle circle = new Circle(10);
		System.out.println("원의 넓이는 " + circle.getArea() + "입니다.");
		System.out.println("원의 반지름은 " + circle.getRadius() + "입니다."); // 은닉이라 외부에 공개된 메서드 통해서 가져올 수 있

		Circle circle2 = new Circle(30);
		System.out.println("원의 반지름은 " + circle2.getRadius() + "입니다.");

		// 변수 = 값 ==> 값을 왼쪽의 변수에 할당한다.

		circle.setRadius(5.0); // private하면 값 변경 불가. get set 해줘야함
		System.out.println("원의 넓이는 " + circle.getArea() + "입니다.");
		System.out.println("원의 반지름은 " + circle.getRadius());

		circle.setRadius(0);
		System.out.println("원의 넓이는 " + circle.getArea() + "입니다.");
		System.out.println("원의 반지름은 " + circle.getRadius());

		circle.setRadius(-10);
		System.out.println("원의 넓이는 " + circle.getArea() + "입니다.");
		System.out.println("원의 반지름은 " + circle.getRadius());

	}

}
