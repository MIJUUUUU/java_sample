package exercise;

public class SumVarialeLegthEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(sum(1, 2, 3, 4)); // 9 1제외 더함
		int[] arr = { 2, 3 };
		System.out.println(sum(1, arr)); // 5
		System.out.println(sum(1, 2, 3, 4, 5)); // 14 1제외 더함

	}

	static int sum(int i1, int... arr) {
		// TODO Auto-generated method stub
		int sum = 0;
		for (int i : arr) {
			sum += i;
		}

		return sum;
	}

}
