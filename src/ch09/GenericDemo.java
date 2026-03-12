package ch09;

public class GenericDemo {

	public static void main(String[] args) {

		// Cup 객체 생성
		// <Beer> 라고 적으면 이 컵에는 Beer 타입만 담을 수 있음
		Cup<Beer> cup = new Cup<>(); // 뒤에는 반복이라 <> 안에 타입 생략 가능

		// Beer 객체를 컵에 넣음
		cup.setBeverage(new Beer());

		// 꺼낼 때도 타입이 Beer로 바로 나옴
		// 그래서 형변환 (Beer) 같은 걸 안 해도 됨
		Beer beverage = cup.getBeverage();

		// Beer 클래스의 drink() 실행
		beverage.drink(); // 맥주를 마신다.

		// Boricha 전용 컵 생성
		// 이 컵에는 Boricha만 담을 수 있음
		Cup<Boricha> cup2 = new Cup<>();

		// 보리차 넣기
		cup2.setBeverage(new Boricha());

		// 꺼내면 Boricha 타입으로 바로 나옴
		Boricha beverage2 = cup2.getBeverage();

		// Boricha의 drink() 실행
		beverage2.drink(); // 보리차를 마신다.

		// 아래 코드는 컴파일 오류 발생
		// 이유: Cup<Beer>에는 Beer만 들어갈 수 있음
		// cup.setBeverage(new Circle());

		// Object circle = cup.getBeverage();
		genericMethod(100);
		genericMethod("hello");

	}

	public static <T> void genericMethod(T data) {
		System.out.println(data);
	}
}

// 제네릭 클래스
// <T>는 타입을 나중에 결정하겠다는 의미
// 즉 T 자리에 Beer, Boricha 등 어떤 타입이든 들어올 수 있음
class Cup<T> {

	// 컵 안에 들어있는 음료 (타입은 T)
	private T beverage;

	// 음료 꺼내기
	// 반환 타입도 T
	public T getBeverage() {
		return beverage;
	}

	// 음료 넣기
	// 매개변수 타입도 T
	public void setBeverage(T beverage) {
		this.beverage = beverage;
	}
}

// 음료의 부모 클래스
class Beverage {

	void drink() {
		System.out.println("음료수를 마신다.");
	}
}

// 보리차 클래스
// Beverage를 상속
class Boricha extends Beverage {

	@Override
	void drink() {
		System.out.println("보리차를 마신다.");
	}
}

// 맥주 클래스
// Beverage를 상속
class Beer extends Beverage {

	@Override
	void drink() {
		System.out.println("맥주를 마신다.");
	}

}