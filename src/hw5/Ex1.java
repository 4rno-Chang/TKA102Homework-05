package hw5;

import java.util.Scanner;

public class Ex1 {
	public static void starSquare(int sideLength) {
		for (int i = 0; i < sideLength; i++) {
			for (int j = 0; j < sideLength; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int inputLength = (int) scn.nextInt();
		starSquare(inputLength);

	}

}
