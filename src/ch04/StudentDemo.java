package ch04;

public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s1 = new Student("철수");
		s1.printInfo();

		Student s2 = new Student("영희", 1);
		s2.printInfo();

		Student s3 = new Student("짱구", 3, 80);
		s3.printInfo();

		Student s4 = new Student("유리", 3, 90);
		s4.increaseScore(15);
		s4.printInfo();

	}

}
