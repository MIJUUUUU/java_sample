package ch08;

public class GarbageCollectDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		new Garbage(0);
//		System.gc();// 가비지컬렉터 실행
//		System.out.println("");
//		System.out.println("");
//		System.out.println("");

		for (int i = 0; i < 3; i++) {
			new Garbage(i);
			System.out.println("");
			System.gc();

		}

	}

}

class Garbage {
	// 필드
	public int no;

	// 생성자
	public Garbage(int no) {
		this.no = no;
		System.out.printf("Garbage(%d) 생성됨 \n", no); // 매개변수 no

	}

	// 객체가 소멸될 때 자동으로 호출되는 메서드
	protected void finalize() { // 상속받은거에서 쓸수있는 protected
		System.out.printf("Garbage(%d) 수거됨 \n", no); // 가장 가까운 no (this.no)

	}
}