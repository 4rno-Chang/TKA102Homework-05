package hw4;

public class Ex2Reverse {
	public static void main(String[] argd) {
		String str = "Hello World";
//		String strRev = new StringBuilder(str).reverse().toString();
//		System.out.println(strRev);

		char[] strArr = str.toCharArray();
		char[] strRev = new char[strArr.length];
		int j = 0;
		for (int i = strArr.length-1; i >= 0; i--) {
			strRev[j++] = strArr[i];
		}
		for(char c : strRev)
			System.out.print(c);
	}
}
