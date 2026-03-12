package ch09;

public class GenericMethodDemo2 {

	public static void main(String[] args) {

		// Ticket 배열
		Ticket[] a = { new Ticket(11000), new Ticket(8000), new Ticket(20000), new Ticket(10000) };

		// Line 배열
		Line[] b = { new Line(11000), new Line(5000) };

		// Ticket 비교
		System.out.println(countGT(a, a[2]));

		// Line 비교
		System.out.println(countGT(b, b[1]));
	}

	// 제네릭 메서드
	// T는 Comparable을 구현한 타입만 가능
	static <T extends Comparable<T>> int countGT(T[] arr, T t) {

		int count = 0;

		for (T element : arr) {

			// element가 t보다 크면 count 증가
			if (element.compareTo(t) > 0) {
				count++;
			}
		}

		return count;
	}
}

// Ticket 클래스
class Ticket implements Comparable<Ticket> {

	int price;

	public Ticket(int price) {
		this.price = price;
	}

	@Override
	public int compareTo(Ticket ticket) {
		return this.price - ticket.price;
	}
}

// Line 클래스 추가
class Line implements Comparable<Line> {

	int length;

	public Line(int length) {
		this.length = length;
	}

	@Override
	public int compareTo(Line line) {
		return this.length - line.length;
	}
}