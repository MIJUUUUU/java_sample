package ch03;

public class MethodCallDemo2 {

	public static void main(String[] args) {
		RefValue ref = new RefValue(); // 주소(객체) 생성
		System.out.println("메서드 호출 전 ref.x의 값은" + ref.x);
		changeReference(ref); // 메소드 명은 소문자로 시작
		System.out.println("메서드 호출  ref.x의 값은" + ref.x);

	}

	public static void changeReference(RefValue ref) { // call by reference ==> read & write
		System.out.println("메서드 ----  시작할 때 ref.x의 값은" + ref.x);
		ref.x++;
		System.out.println("메서드 ---- 종료할 때 ref.x의 값은" + ref.x);

	}

}

class RefValue { // RefValue는 참조 데이터타입
	int x;// 초기화 0
}
