package ch08;

import java.util.Calendar;

public class CalendarDemo {

	public static void main(String[] args) {
		// Calendar 클래스 예시
		Calendar c = Calendar.getInstance();
		System.out.println(Calendar.AM);
		System.out.println(Calendar.DAY_OF_WEEK); // 한달 내에서의 날짜
		System.out.println(Calendar.YEAR); // 연도
		System.out.println(Calendar.MONTH); // 월(0~11)

		System.out.println(c.get(Calendar.YEAR)); // 2026 (Calendar.YEAR)
		System.out.println(c.get(Calendar.MONTH) + 1); //
		System.out.println(c.get(Calendar.AM_PM));
		System.out.println(c.get(Calendar.HOUR));
		System.out.println();
		System.out.println();
		System.out.println();

	}

}
