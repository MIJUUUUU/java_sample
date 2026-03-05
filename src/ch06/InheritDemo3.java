package ch06;

public class InheritDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ColoredBox b = new ColoredBox("빨간"); // 자식생성자 호출

	}

}

class Box {
	public Box() {
//		System.out.println("부모 생성자가 호출되었습니다.");
	}

	public Box(String s) { // 부모,기본x 매개변수 o
		System.out.println("부모 생성자가 호출되었습니다.");
	}
}

class ColoredBox extends Box { // 자식 , 기본생성자o, 매개변수 x
	public ColoredBox(String color) {
		System.out.println(color + "색 박스가 생성되었습니다.");

	}
}