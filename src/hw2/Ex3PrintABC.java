package hw2;

public class Ex3PrintABC {
	public static void abcUnicode(int startUnicode, int englishNum) {
		for(int i = 0; i <= englishNum; i++) {
			int unicode = startUnicode;
			unicode += i;
			for(int j = 0; j <= i; j++) 
				System.out.print((char)unicode);
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		abcUnicode(65, 5);
	}
}
