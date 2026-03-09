package exercise06;

public class OverrideTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car("파랑", 200, 1000, 5);
		c.show();

		System.out.println();
		Vehicle v = c;
		v.show();

	}

}

class Vehicle {// 부모
	// 필드
	String color;
	int speed;

	// 생성자
	public Vehicle(String color, int speed) {
		this.color = color;
		this.speed = speed;
	}

	// 메서드
	void show() {
		System.out.println("색 : " + color + " 속도 : " + speed);
	}
}

class Car extends Vehicle { // 자식
	// 필드
	int displacement;
	int gears;
	// 생성자

	public Car(String color, int speed, int displacement, int gears) {
		super(color, speed);
		this.displacement = displacement;
		this.gears = gears;

	}

	// 메서드

	void show() {
		System.out.println("색 : " + color + ", 속도 : " + speed + ", 변위 : " + displacement + ", 기어 : " + gears);
	}
}
