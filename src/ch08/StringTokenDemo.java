package ch08;

import java.util.StringTokenizer;

public class StringTokenDemo {

	public static void main(String[] args) {
		String s = "of!the!people,!by!the!people,!for!the!people";
		StringTokenizer st = new StringTokenizer(s, ",");

		System.out.println(st.countTokens());

		while (st.hasMoreTokens()) {
			System.out.println(st.nextToken().trim()); // .trim -> 양 옆의 공백 자르기

		}
		st.nextToken(); // token 다 끝났기 때문에 오류남 없다고

	}

}
