package hw4;

public class Ex1FindAvg {

	public static void main(String[] args) {
		int[] arr = { 29, 100, 39, 41, 50, 8, 66, 77, 95, 15 };
		double avg = 0;
		for (int i : arr) {
			avg += i;
		}
		avg /= arr.length;
		System.out.println("平均:"+ avg);
		System.out.print("大於平均的數:");
		for (int i : arr) {
			if(i > avg) {
				System.out.print(i + " ");
			}
		}
	}

}
