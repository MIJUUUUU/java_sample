package ch08;

import java.text.MessageFormat;

public class MessageFormatDemo {

	public static void main(String[] args) {
		// java.text 패키지 - MessageFormat
		String msg = MessageFormat.format("{0}/{1}={2}", 10, 2, 5);
		System.out.println(msg);

		msg = MessageFormat.format("{0}/{1}={0},{0},{0}", new String[] { "2", "1", "2" }); // 가변개수 인자는 배열로 취급
		System.out.println(msg);

	}

}
