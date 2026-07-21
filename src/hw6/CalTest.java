package hw6;

import java.util.Scanner;

public class CalTest {
	public static void main() throws CalException {
		Calculator calc = new Calculator();
		
		try {
			Scanner scn = new Scanner(System.in);
			
			System.out.println("X = ");
			calc.setX(scn.next());
			
			System.out.println("Y = ");
			calc.setY(scn.next());
		} catch (CalException e) {
			e.printStackTrace();
		}
		System.out.println(calc.power());
	}
}
