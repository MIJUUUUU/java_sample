package exercise07;

import java.util.Arrays;

public class Ex3_3 {

	public static void main(String[] args) {
		// Arrays.sort() 코드
		Book[] books = { new Book(15000), new Book(50000), new Book(20000) };

		System.out.printf("정렬 전 : %s\n", Arrays.toString(books));
		Arrays.sort(books);
		System.out.printf("정렬 후 : %s", Arrays.toString(books));

	}
}

class Book implements Comparable {
	// 필드
	int price;

	// 생성자
	public Book(int price) {
		this.price = price;
	}

	public String toString() {
		return "Book [price = " + price + "]";
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Book book) {
			return this.price - book.price;
		}
		return -99999;
	}

}