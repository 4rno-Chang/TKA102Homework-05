package hw2;

public class Ex1SumAndMulti {
	public static int sum(int x) {
		int sum = 0;
		for(int i = 0; i <= x; i++) {
			if(i % 2 == 0)
				sum += i;
		}
		return sum;
	}
	
	public static int factorial1(int x) {
		int answer = 1;
		for(int i = 1; i <= x; i++)
			answer *= i;
		return answer;
	}
	
	public static int factorial2(int x) {
		int answer = 1, i = 1;
		while(i++ < x) 
			answer *= i;
		return answer;
	}
	
	public static void square(int x) {
		for(int i = 1; i <= x; i++)
			System.out.print(i * i + " ");
	}
	
	public static void main(String[] args) {
		System.out.println(sum(1000));	//answer 1, 250500
		System.out.println(factorial1(10));	//answer 2, 362880
		System.out.println(factorial2(10));	//answer 3, 362880
		square(10);	//answer 4
		
	}
	
	
}
