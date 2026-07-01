package hw1;

public class Ex5Compound {

	public static void main(String[] args) {
		double value = 1500000;   //價值
		double interest = 0.02f;  //利率
		int n = 10;				  //期數
		
		for(int i =0; i < n; i++) {
			value = value * (1 + interest);
		}
		
		System.out.println(value);
		
	}

}
