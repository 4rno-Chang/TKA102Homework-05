package hw5;

public class Ex3 {
	public static int maxElement(int[][] arr) {
		int max = arr[0][0];
		for (int i = 0; i < arr.length; i++) {
			for (int j : arr[i]) {
				if (j > max)
					max = j;
			}
		}
		return max;
	}

	public static double maxElement(double[][] arr) {
		double max = arr[0][0];
		for (int i = 0; i < arr.length; i++) {
			for (double j : arr[i]) {
				if (j > max)
					max = j;
			}
		}
		return max;
	}

	public static void main() {

		int[][] intArr = { { 1, 6, 3 }, { 9, 5, 2 } };
		double[][] doubleArr = { { 1.2, 3.5, 2.2 }, { 7.4, 2.1, 8.2 } };

		System.out.println(maxElement(intArr));
		System.out.println(maxElement(doubleArr));
	}
}
