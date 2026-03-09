package ch07;

public class CoinDemo {

	public static void main(String[] args) {
		// 07. 인터페이스와 상수 예제
		System.out.println("Dime은 " + Coin.DIME + "센트입니다. ");
//		Coin coin = new Coin(); //X static 은 객체 만들지않고 쓸 수 있어서 그냥 Coin

	}

}

interface Coin { // new 하면 메소드 영역으로 올라감 상수풀에 / Coin.PENNY Coin.NICKEL 이런식으로 가져욤.
	public static final int PENNY = 1, NICKEL = 5, DIME = 10, QUARTER = 25;
}