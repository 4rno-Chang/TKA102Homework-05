package hw4;

public class Ex3Planet {
	public static void main(String[] args) {
		String[] planet = { "mercury", "venus", "earth", "mars", "jupiter", "saturn", "uranus", "neptune" };
		int vowelsCount = 0;
		for (String arr : planet) {
			for (char c : arr.toCharArray()) {
				switch (c) {
				case 'a':
				case 'e':
				case 'i':
				case 'o':
				case 'u':
					vowelsCount++;
				default:
					break;
//				case 'a', 'e', 'i', 'o', 'u' -> vowelsCount++;
				}
			}
		}
		System.out.println(vowelsCount);
	}
}
