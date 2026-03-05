package ch05;

public class ArrayIncrementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] x = { 0, 1, 2 };

		System.out.println("호출 전 x[0] = " + x[0]);
		change(x);
		System.out.println("호출 후 x[0] = " + x[0]);

	}

	public static void change(int[] a) {
		System.out.println("변경 전 a[0] = " + a[0]);
		a[0]++;
		System.out.println("변경 후 a[0] = " + a[0]);

	}

}
