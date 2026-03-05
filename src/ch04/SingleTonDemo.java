package ch04;

public class SingleTonDemo {

	public static void main(String[] args) {
		// Singleton s= new Singleton();

		Singleton s1 = Singleton.getInstance();
		Singleton s2 = Singleton.getInstance(); // singleton 객체를 s1과 s2에 할당

		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s1 == s2);

	}

}
