package ch07;

public class ControllableDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Controllable[] controllables = { new TV(), new Computer(), new Notebook() }; // 부모타입으로 세개의 자식을 전부 넣어줌

		for (Controllable controllable : controllables) {
			controllable.turnOn();
			controllable.turnOff();
			controllable.repair();
		}
		Controllable.reset1();

	}

}
