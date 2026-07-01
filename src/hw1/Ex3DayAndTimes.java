package hw1;

public class Ex3DayAndTimes {

	public static void main(String[] args) {
		int seconds = 256559;
		int minutes = seconds / 60 % 60;
		int hours = seconds / 60  / 60 % 24;
		int days = seconds / 60 / 60 / 24 % 24;
		
		System.out.println(seconds + "秒為" + days + "天" + hours + "時" + minutes + "分" + (seconds - days * 60 * 60 * 24 - hours * 60 *60 - minutes * 60) + "秒");
	}

}
