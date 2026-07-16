package hw4;

import java.util.Scanner;

public class Ex5WhichDay {
	public static int calcDays(int year, int month, int day) {
		int days = 0;

		for (int i = 1; i < month; i++) {
			switch (i) {
			case 1, 3, 5, 7, 8, 10, 12: // 大月
				days += 31;
				break;
			case 4, 6, 9, 11: // 小月
				days += 30;
				break;
			case 2: // 2月, 判斷是不是閏年
				if (year % 4 == 0) // 閏年, 2月29天
					days += 29;
				else
					days += 28; // 非閏年, 2月28天
				break;
			default:
				break;
			}
		}
		days += day;

		return days;
	}

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int days = 0;

		int[] inputIntYMD = new int[3]; // system.in 輸入時先用字串存, 後面轉成int array, 先declare. [0]->年, [1]->月, [2]->日
		boolean canCalc; // 判斷system.in的日期合不合法, e.g.不能有負數, 大月大於31天, 小月大於30天, 2月天數等
//		int testY = 1984, testM = 9, testD = 8;

		do {
			canCalc = true;
			System.out.println("輸入年月日, 格式:年 月 日");
			// String.trim(), String.split("\\s+"), 切除字串空格
			String[] inputStrYMD = scn.nextLine().trim().split("\\s+");

			for (int i = 0; i < inputIntYMD.length; i++) {
				// 將inputStrYMD(System.in輸入後並切割空格好後的String arr)轉成int arr
				inputIntYMD[i] = Integer.parseInt(inputStrYMD[i]);

				if (inputIntYMD[i] <= 0) { // 年, 月, 日任一不能有負
					canCalc = false;
				}
			}

			switch (inputIntYMD[1]) { // 月
			case 1, 3, 5, 7, 8, 10, 12:
				if (inputIntYMD[2] > 31) { // 大月小於等於31天
					canCalc = false;
				}
				break;
			case 4, 6, 9, 11:
				if (inputIntYMD[2] > 30) { // 小月小於等於30天
					canCalc = false;
				}
				break;
			case 2:
				if (inputIntYMD[0] % 4 == 0) { // 閏年
					if (inputIntYMD[2] > 29) // 2小於等於29天
						canCalc = false;
				} else { // 非閏年
					if (inputIntYMD[2] > 28) // 2月小於等於28天
						canCalc = false;
				}
				break;
			default:
				canCalc = false;
			}
		} while (!canCalc);

		days = calcDays(inputIntYMD[0], inputIntYMD[1], inputIntYMD[2]);
		System.out.println(inputIntYMD[0] + "年" + inputIntYMD[1] + "月" + inputIntYMD[2] + "日, 為" + inputIntYMD[0]
				+ " 年第 " + days + " 天");
	}

}
