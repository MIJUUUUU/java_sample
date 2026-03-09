package exercise06;

public class Circle_pro1 {

	public static void main(String[] args) {
		// 06상속 p.54 프로그래밍 문제 1
		ColoredCircle a = new ColoredCircle(5, "빨간");

	}

}

class Circle1 { // 부모
	public Circle1() {

	}

	public Circle1(int radius) {
		System.out.println("반지름이 " + radius + "인 원이다.");
	}
}

class ColoredCircle extends Circle1 { // 자식
	public ColoredCircle(int radius, String color) {
		super(radius);
		System.out.println("반지름이 " + radius + "인 " + color + "원이다.");
	}

}