package ch07;

public class AnimalDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Cat cat = new Cat(); // Cat 객체 생성
		Dog dog = new Dog(); // Dog 객체 생성

		Animal animal = cat; // Cat → Animal 타입으로 업캐스팅 (자동 형변환) //자식->부모타입

		makeSound(dog); // Dog 객체를 전달 (Dog → Animal로 업캐스팅되어 전달됨)
		makeSound(cat); // Cat 객체를 전달 (Cat → Animal로 업캐스팅되어 전달됨)
	}

	public static void makeSound(Animal animal) {
		// 매개변수 타입이 Animal 이므로
		// Dog, Cat처럼 Animal을 구현한 객체는 모두 전달 가능

		animal.sound();
		// 다형성 발생
		// animal의 타입은 Animal 이지만
		// 실제 객체가 Dog이면 Dog.sound()
		// 실제 객체가 Cat이면 Cat.sound() 실행됨

		if (animal instanceof Dog dog) {
			// animal 객체가 Dog 타입인지 확인
			// 맞다면 Dog 타입 변수 dog 로 자동 형변환

			dog.산책();
			// Dog 클래스에만 있는 메서드 실행
			// Cat 객체일 경우에는 실행되지 않음
		}
	}

}

/**
 * @param : none
 * @return : void 소리를 내는 동물의 경우에 활용할 수 있는 interface
 * 
 */
interface Animal {

	void sound();
	// Animal을 구현하는 클래스는 반드시 sound() 메서드를 구현해야 함
}

class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("멍멍");
		// Dog 객체의 sound() 구현
	}

	public void 산책() {
		System.out.println("산책을 한다");
		// Dog 클래스만 가지고 있는 메서드
	}

}

class Cat implements Animal {

	@Override
	public void sound() {
		System.out.println("야옹");
		// Cat 객체의 sound() 구현
	}

}