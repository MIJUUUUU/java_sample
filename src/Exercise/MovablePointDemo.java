package exercise;

public class MovablePointDemo {

	public static void main(String[] args) {
		// Point 클래스의 toString()메서드는 좌표를 나타내는 문자열 반환
		// MovablePoint 클래스 toString()메서드는 좌표와 이동속도 나타내는 문자열 반환.
		MovablePoint m1 = new MovablePoint(3, 5, 1, 2);
		System.out.println(m1);

	}
}

class Point { // 부모
	private int x, y;

	public Point(int x, int y) {
		this.x = x;
		this.y = y;

	}

	@Override
	public String toString() {
		return "(" + x + "," + y + ")";
	}

}

class MovablePoint extends Point { // 자식
	private int xSpeed, ySpeed;

	public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
		super(x, y);

		this.xSpeed = xSpeed;
		this.ySpeed = ySpeed;
	}

	@Override
	public String toString() {
		return super.toString() + " speed(" + xSpeed + "," + ySpeed + ")";
	}

}
