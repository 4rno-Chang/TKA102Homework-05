package hw2;

public class Ex2ForNum {
	public static void printNums(int x) {
		for(int i = x; i >= 1 ; i--) {
			for(int j = 1; j <= i; j++)
				System.out.print(j + " ");
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		printNums(10);
	}
}
