package hw3;

import java.util.Arrays;
import java.util.Scanner;

public class Ex2GuessTheNum {
	public int generateRandomNum() {
		Scanner scan = new Scanner(System.in);
		int[] numbers = new int[2];
		String data;
		do {
			//If the user's numbers are out of range.
			System.out.println("Please enter the minimum and maximum numbers between 0 and 99");
			data = scan.nextLine();
			if (!(data.isEmpty())) {
				for (int i = 0; i < numbers.length; i++) {
					numbers[i] = Integer.parseInt((data).split(" ")[i]);
				}
			}
			Arrays.sort(numbers);
		} while (numbers[0] < 0 || numbers[1] > 99 || data.isEmpty() || numbers[0] == numbers[1]);
		
		
		return (int) (Math.random() * (numbers[1] - numbers[0]) + numbers[0]);
	}

	public void guess(int theRandomNum){
		Scanner scan = new Scanner(System.in);
		int guessNum;
		do {
			System.out.println("Let's play a guessing game. Please enter a number.");
			guessNum = Integer.parseInt((scan.nextLine()));
			if(guessNum < theRandomNum) {
				System.out.println("Your guess is too low.");	//猜太小
			}else if(guessNum > theRandomNum){
				System.out.println("Your guess is too high.");//猜太大
			}else {
				System.out.println("Congratulations!! You guessed the correct number.");//猜中
			}
		}while (theRandomNum != guessNum);
		
	}
	public static void main(String[] args) {
		Ex2GuessTheNum guessNum = new Ex2GuessTheNum();
		int randomNum = guessNum.generateRandomNum();
//		System.out.println(randomNum);
		guessNum.guess(randomNum);
	}

}