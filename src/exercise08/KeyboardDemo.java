package exercise08;

public class KeyboardDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Keyboard k1 = new Keyboard.Builder().setName("Logitec").setModel("K120").setPrice(15000).build();
		Keyboard k2 = new Keyboard.Builder().setName("Logitec").setModel("K130").build();

		System.out.println(k1.any);
		System.out.println(k2.price);

	}

}

class Keyboard {

	String name;
	String model;
	String any;
	int price;

	// private 생성자
	private Keyboard(Builder builder) {
		this.name = builder.name;
		this.model = builder.model;
		this.any = builder.any;
		this.price = builder.price;

	}

	// Builder 클래스
	static class Builder {
		String name;
		String model;
		String any;
		int price;

		Builder setName(String name) {
			this.name = name;
			return this;
		}

		Builder setModel(String model) {
			this.model = model;
			return this;
		}

		Builder setAny(String any) {
			this.any = any;
			return this;
		}

		Builder setPrice(int price) {
			this.price = price;
			return this;
		}

		Keyboard build() {
			return new Keyboard(this);
		}
	}
}