package hw5;

public class Ex5 {
	//code pool and string
	public static String getAuthCodeMethod1() {
		String authCodePool = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvwxyz" + "0123456789";
		String authCode = "";

		for (int i = 0; i < 8; i++) {
			int randomIndex = (int) (Math.random() * (26 + 26 + 10));
			authCode += authCodePool.charAt(randomIndex);
		}
		
		return authCode;
	}
	
	//code pool and string builder 
	public static String getAuthCodeMethod2() {
		String authCodePool = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvwxyz" + "0123456789";
		StringBuilder authCodeSB = new StringBuilder();

		for (int i = 0; i < 8; i++) {
			int randomIndex = (int) (Math.random() * (26 + 26 + 10));
			authCodeSB.append(authCodePool.charAt(randomIndex));
		}

		return authCodeSB.toString();
	}
	
	//random unicode code and string
	public static String getAuthCodeMethod3() {
		String authCode = ""; // by string
		int randomCodeIndex = 0;

		while (authCode.length() < 8) {
			randomCodeIndex = (int) (Math.random() * (122 - 48 + 1) + 48);
			// 0-9: 48-57
			// A-Z: 65-90
			// a-z: 97-122
			if ((randomCodeIndex >= 48 && randomCodeIndex <= 57) || (randomCodeIndex >= 65 && randomCodeIndex <= 90)
					|| (randomCodeIndex >= 97 && randomCodeIndex <= 122)) {
				authCode += (char) (randomCodeIndex);	 // by string
			}
		}
		
		return authCode;	 // by string
	}
	
	//random unicode code and string builder
	public static String getAuthCodeMethod4() {
		StringBuilder authCodeSB = new StringBuilder(); // by string builder
		int randomCodeIndex = 0;

		while (authCodeSB.length() < 8) {
			randomCodeIndex = (int) (Math.random() * (122 - 48 + 1) + 48);
			// 0-9: 48-57
			// A-Z: 65-90
			// a-z: 97-122
			if ((randomCodeIndex >= 48 && randomCodeIndex <= 57) || (randomCodeIndex >= 65 && randomCodeIndex <= 90)
					|| (randomCodeIndex >= 97 && randomCodeIndex <= 122)) {
				authCodeSB.append((char) (randomCodeIndex));
			}
		}
		return authCodeSB.toString();
	}

	public static void main() {
		System.out.println("method1, code pool and string\t\t\t" + getAuthCodeMethod1());
		System.out.println("method2, code pool and string builder\t\t" + getAuthCodeMethod2());
		System.out.println("method3, Unicode code and string\t\t" + getAuthCodeMethod3());
		System.out.println("method4, Unicode code and string builder\t" + getAuthCodeMethod4());
	}
}
