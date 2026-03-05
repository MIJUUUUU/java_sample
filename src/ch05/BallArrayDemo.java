package ch05;

public class BallArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Ball[] balls = new Ball[5]; // 고정된 크기에 5라는 크기 지정
		balls[0] = new Ball(5); // Ball[] 배열에는 Ball 객체만 들어갈 수 있다
								// 그래서 new Ball()로 객체를 만들어 넣어야 한다
		balls[1] = new Ball(10);

		for (Ball ball : balls) {// balls에 있는 배열 하나씩 꺼내서 ball에 넣어줌
//			ball.info(); 

			System.out.println(ball); /*
										 * ball.toString()인데 toString은 object라 생략 근데 원래 toString() 실행하면 이상한 해시코드 나옴. 그래서
										 * 아래 메서드에 새로운 toString()을 생성해주면서 ball했을때 밑 메서드 toString을 가져오게 하는 것.
										 * 
										 */

		}

	}

}

class Ball {

	// 변수
	int radius;

	// 생성자
	public Ball(int radius) {
		this.radius = radius;

	}

	// 메서드
	public void info() {
		System.out.println("크기가" + radius + "인 공입니다.");
	}

	// 모든 객체의 조상은 Object이다. 부모로부터 물려받은 toString (ch05.Ball@1dbd16a6)을 오버라이딩 해보자.
	// 부모(Object)의 toString을 그대로 쓰지 않고 내가 새로 정의해서 사용하겠다.
	@Override
	public String toString() {
		return String.format("Ball [radius = %d]", radius);
	} // 이렇게 오버라이드 시켜놓으면 변수이름만 찍어도
}
