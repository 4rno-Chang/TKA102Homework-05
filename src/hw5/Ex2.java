package hw5;

public class Ex2 {
	public static void randAvg(int[] intArr) {
		int avg = 0;
		for(int i : intArr) {
			System.out.print(i+ " ");
			avg+=i;
		}
		avg/=intArr.length;
		
		System.out.print("\nAvg is " + avg);
	}
	public static void main() {
		int[] arr = new int[10];
		
		for(int i = 0; i< arr.length; i++) {
			arr[i] = (int)(Math.random() * 100+1);
			
		}
		randAvg(arr);
	}
}
