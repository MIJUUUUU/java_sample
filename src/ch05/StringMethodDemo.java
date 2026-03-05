package ch05;

public class StringMethodDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hi";
		String s2 = "Java";
		String s3 = "hello";

		System.out.println("s1의 문자열 길이는 ? " + s1.length());
		System.out.println(s2.charAt(2));
		System.out.println(s2.toUpperCase() + ":" + s2);// 오리지널 메세지는 불변객체라서 뒤에 s2는 대문자로 안 바뀜

		// 서브스트링
		System.out.println(s3.substring(1));// 1번부터 끝까지 잘라줘 ello
		System.out.println(s3.substring(1, 3));// 1~ 3번 사이만 남아있음. el 1,2

	}

}
