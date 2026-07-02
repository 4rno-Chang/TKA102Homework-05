package hw3;

import java.util.Arrays;
import java.util.Scanner;

public class Ex1Triangle {
	public double[] enterLength() {
		Scanner scan = new Scanner(System.in);
		String data;
		double[] sideLength = new double[3];
		do {
			// if user enter negative num or 0
			System.out.println("Please enter 3 numbers, include float-point numbers.");
			data = scan.nextLine();
			if (!(data.isEmpty())) {
				for (int i = 0; i < sideLength.length; i++) {
					sideLength[i] = Double.parseDouble((data).split(" ")[i]);
				}
			}
		} while ((sideLength[0] <= 0 || sideLength[1] <= 0 || sideLength[2] <= 0) || data.isEmpty());
		Arrays.sort(sideLength);

		return sideLength;
	}
	public String judge(double[] sideLength) {
		double judgeLength = sideLength[0] + sideLength[1]; // min length + 2nd min length
		double[] lengthSquare = new double[3];

		for (int i = 0; i < lengthSquare.length; i++) {
			lengthSquare[i] = sideLength[i] * sideLength[i];
		}

		if (judgeLength > sideLength[2]) {
			if (sideLength[0] == sideLength[1] || sideLength[0] == sideLength[2] || sideLength[1] == sideLength[2]) {
				if (sideLength[0] == sideLength[1] && sideLength[0] == sideLength[2])
					return "This is a equilateral triangle"; // 正三角
				else
					return "This is a isosceles triangle"; // 等腰三角形
			} else if (lengthSquare[2] == lengthSquare[0] + lengthSquare[1]) {
					return "This is a right triangle"; // 直角三角形
			} else if (lengthSquare[2] < lengthSquare[0] + lengthSquare[1])
				return "This is a acute triangle"; // 銳角三角形
			else if (lengthSquare[2] > lengthSquare[0] + lengthSquare[1])
				return "This is a obtuse triangle"; // 鈍角三角形
			else
				return "This is a triangle"; // 一般三角形
		} else
			return "This is not a triangle"; // 不是三角形
	}

	public static void main(String[] args) {
		double[] sideLength = new double[3];
		Ex1Triangle triangle = new Ex1Triangle();
		sideLength  = triangle.enterLength();
		System.out.println(triangle.judge(sideLength));
	}

}
