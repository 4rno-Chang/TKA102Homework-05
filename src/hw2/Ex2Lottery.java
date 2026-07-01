package hw2;

public class Ex2Lottery {
	public static void lottery(int allNum) {
		int totalNums = 0;
		for(int i = 1; i <= allNum; i++) {
//			if(i % 10 != 4 && (i / 10 != 4 && i / 10 % 10 != 4)) {
			if(i % 10 != 4 && i / 10 != 4) {
				totalNums ++;
				System.out.print(i + " ");
			}
		}
		System.out.println();
		System.out.println(totalNums);
	}
	
	public static void main(String[] args) {
		lottery(49);
	}
}