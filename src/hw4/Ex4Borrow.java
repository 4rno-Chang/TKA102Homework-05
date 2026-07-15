package hw4;

import java.util.Scanner;

public class Ex4Borrow {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int[][] borrow = { { 25, 2500 }, { 32, 800 }, { 8, 500 }, { 19, 1000 }, { 27, 1200 } };
		int needHowMuch;
		int[] canBorrow = new int[5];
		int canBorrowCount = 0;

		do {
			System.out.println("借多少?");
			needHowMuch = scn.nextInt();
		} while (needHowMuch <= 0);
//		System.out.println(needHowMuch);

		for (int i = 0; i < borrow.length; i++) {
			if(needHowMuch <= borrow[i][1])
				canBorrow[canBorrowCount++] = borrow[i][0];
		}

		for (int i : canBorrow) {
			if (i != 0)
				System.out.print(i + ", ");
		}
		System.out.print("可借, 共" + canBorrowCount + "人");
	}

}
