package ch08;

import java.util.Arrays;

public class ArraysDemo {

	public static void main(String[] args) {
		String[] arr = { "j", "a", "v", "a" }; // 크기는 고정이지만 안에 있는 값은 바뀜 -> 가변객체
		String[] arr2 = { "j", "a", "v", "a" };

		System.out.println(Arrays.equals(arr, arr2));
		Arrays.sort(arr); // 정렬
		System.out.println(Arrays.toString(arr)); // arr배열 안에 있는 문자열 출력
		System.out.println(Arrays.equals(arr, arr2)); // 크기, 각 원소의 값 같아야 true

		String[] arr1 = Arrays.copyOf(arr, 2);
		System.out.println(Arrays.toString(arr1));

		int index = Arrays.binarySearch(arr, "j");
		System.out.println(index);

	}

}
