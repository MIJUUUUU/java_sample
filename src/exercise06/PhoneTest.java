package exercise06;

public class PhoneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Phone[] phones = { new Phone("황진이"), new Telephone("길동이", "내일"), new Smartphone("민국이", "갤러그") };
		for (Phone p : phones) {
			if (p instanceof Smartphone smartphone) {
				smartphone.playGame();
			}

			else if (p instanceof Telephone telephone) {
				telephone.autoAnswering();
			}

			else if (p instanceof Phone phone) {
				phone.talk();
			}
		}
	}

}

class Phone { // 부모
	// 필드
	protected String owner;

	// 생성자
	public Phone(String owner) {
		this.owner = owner;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	// 메서드
	void talk() {
		System.out.println(getOwner() + "가 통화중");
	}

}

class Telephone extends Phone { // 자식
	// 필드
	private String when;

	// 생성자
	public Telephone(String owner, String when) {
		super(owner);
		this.when = when;
	}

	public Telephone(String owner) {
		super(owner);
	}

	public String getWhen() {
		return when;
	}

	public void setWhen(String owner, String when) {
		this.when = when;
	}

	// 메서드
	void autoAnswering() {
		System.out.println(getOwner() + "가 부재중이니 " + getWhen() + " 전화요망");
	}

}

class Smartphone extends Telephone { // 자자식
	// 필드
	private String game;

	// 생성자
	public Smartphone(String owner, String game) {
		super(owner);
		this.game = game;
	}

	public String getGame() {
		return game;
	}

	public void setGame(String game) {
		this.game = game;
	}

	// 메서드
	void playGame() {
		System.out.println(getOwner() + "가 " + getGame() + "중");
	}

}