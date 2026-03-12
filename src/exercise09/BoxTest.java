package exercise09;

public class BoxTest {

	public static void main(String[] args) {
		// Box라는 제네릭 클래스는 어떤 객체라도 보관할 수 있고, 끄집어낼 수 있음
		// 09.제네릭 프로그래밍문제 1
		Box<Integer> i = new Box<>(100);
		i.setSource(Integer.valueOf(100));
		System.out.println(i.getSource());

		Box<String> s = new Box<>("만능이네!");
		s.setSource("만능이네!");
		System.out.println(s.getSource());

	}

}

class Box<T> {
	private T source;

	public Box(T source) {
		this.source = source;
	}

	public T getSource() {
		return source;
	}

	public void setSource(T source) {
		this.source = source;
	}

}
