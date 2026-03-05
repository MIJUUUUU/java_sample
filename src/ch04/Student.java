package ch04;

public class Student {
	String name = "";
	int grade;
	int score;

	public Student() {
		this("이름없음", 1, 0);
	}

	public Student(String name) {
		this(name, 1, 0);
	}

	public Student(String name, int grade) {
		this(name, grade, 0);
	}

	public Student(String name, int grade, int score) {
		this.name = name;
		this.grade = grade;
		this.score = score;

		if (0 < score && score <= 100) {
			this.score = score;
		}

		else if (score < 0 || 100 < score) {
			System.out.print("점수는 0과 100 범위");
		}

	}

	void increaseScore(int amount) {
		if (amount <= 100)
			score += amount;

		if (score > 100)
			score = 100;

	}

	void printInfo() {
		System.out.printf("이름 : \"%s\" , 학년 = %d, 점수 = %d점\n", name, grade, score);
	}

}
