package exercise07;

public class Ex3_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Conparable comp = new Comparable(); // 내용이 아무것도 없는 미완성 설계도라서 이렇게 x

		Line line1 = new Line(3);
		Line line2 = new Line(5);
//		Line line3 = null;
//		Circle circle  new Circle();
//		
//		int res = line2.compareTo(line3); // NullPointerException
		int res = line1.compareTo(line2); // ClassCastException
		System.out.println(res);

		if (res == -99999) {
			System.out.println("선과 비교할 수 없는 객체입니다.");
		}

		else if (res > 0) {
			System.out.println("line1이 더 깁니다.");

		}

		else if (res == 0) {
			System.out.println("길이가 같습니다.");

		} else {
			System.out.println("line2이 더 깁니다.");

		}
	}

}

class Line implements Comparable { // 추상화 높은 클래스 //comparable이 line의 부
	int length;

	@Override
	public int compareTo(Object o) { // 다형성, Object o <- 조상님을 매개변수를 넣으면 조상님의 자손은 다 형변환되어서 들어갈 수 있음.
		if (o instanceof Line line)
			if (this.length < line.length) {
				return this.length - line.length;
			}
		return -99999;
	}

	public Line(int length) {
		this.length = length;
	}

}
