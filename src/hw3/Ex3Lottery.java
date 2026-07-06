package hw3;

import java.util.Arrays;
import java.util.Scanner;

public class Ex3Lottery {
	final int allCountNum = 49; // 共幾個數字
	int[] canChooseNums = new int[allCountNum]; // 可提供的數字
	int unluckNum; // 不要的數字
	int[] provideNums = new int[6]; // 提供參考的數字

	public int setUnluckNum() { // 輸入不要的數字
		Scanner scan = new Scanner(System.in);
		int unluck = 0;
		do {
			System.out.println("Please enter your unlucky number(1 to 9).");
			unluck = scan.nextInt();
		} while (unluck >= 10 || unluck <= 0); // 防呆
		return unluck;
	}

	public int chooseNums(int unluckNum) { // 可選的數字(全部)
		int numbers = 0;
		for (int i = 1; i <= allCountNum; i++) {
			if ((i >= unluckNum * 10 && i <= (unluckNum * 10 + 9)) || i % 10 == unluckNum) {
				continue;
			} else {
				canChooseNums[numbers++] = i;
			}
		}
		Arrays.sort(canChooseNums);
		return numbers;
	}

	public void provideRandomNums(int[] canChooseNums, int unluckNum) { // 提供參考的數字
		int provideNumsCount = 0;

		while (provideNums[provideNums.length - 1] == 0) {
			int random = (int) (Math.random() * allCountNum) + 1;
			boolean canProvide = true;

			for (int i = 0; i < provideNums.length; i++) {
				if (random == provideNums[i])
					canProvide = false;
			}
			if (Arrays.binarySearch(canChooseNums, random) < 0)
				canProvide = false;
			if (canProvide) {
				provideNums[provideNumsCount++] = random;
			}
		}

		Arrays.sort(provideNums);

	}

	public void printNums(int[] printNumsArr, String prompt) {	//	print numbers array
		System.out.println(prompt);

		// 把陣列的0移到最後
		int j = 0;
		for (int i = 0; i < canChooseNums.length; i++) {
			int startNonZero = 0;
			if (canChooseNums[i] != 0) {
				startNonZero = i;
				canChooseNums[j++] = canChooseNums[i];
			}
			if (startNonZero != 0)
				canChooseNums[i] = 0;
		}

		for (int i = 0; i < printNumsArr.length; i++) {
			if (printNumsArr[i] == 0)	//不要印0
				continue;
			if (i % 6 == 0 && i != 0)	//每6個數換行
				System.out.println();
			System.out.print(printNumsArr[i] + "\t");
		}
		System.out.println();

		Arrays.sort(canChooseNums); // 前面有動過, 重新排回來, 避免bug
	}

	public static void main(String[] args) {
		Ex3Lottery lottery = new Ex3Lottery();
		lottery.unluckNum = lottery.setUnluckNum();
//		lottery.unluckNum = 1;	//for test without set unlucky num, 1 to 9
		System.out.println("You have " + lottery.chooseNums(lottery.unluckNum) + " numbers to choose.");
		lottery.printNums(lottery.canChooseNums, "Here are all the numbers you can choose from:");
		lottery.provideRandomNums(lottery.canChooseNums, lottery.unluckNum);
		lottery.printNums(lottery.provideNums, "Here are some numbers to help you choose.");

	}

}
