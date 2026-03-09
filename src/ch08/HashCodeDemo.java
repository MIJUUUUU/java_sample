package ch08;

public class HashCodeDemo {

	public static void main(String[] args) {

		Keyboard1 k1 = new Keyboard1("Logitec");
		Keyboard1 k2 = new Keyboard1("Logitec");

		System.out.println("k1 해시코드: " + k1.hashCode());
		System.out.println("k2 해시코드: " + k2.hashCode());

	}
}

class Keyboard1 {

	String name;

	public Keyboard1(String name) {
		this.name = name;
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}
}
