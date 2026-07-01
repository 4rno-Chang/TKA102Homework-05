package hw1;

public class Ex6printFive {
    public static void main(String[] args) {
    	System.out.println(5 + 5);
    	//print 10, 10 = (int)5 + (int)5
    	System.out.println(5 + '5');
//    	System.out.println("\u0035");	//(3 * 16^1) + (5 * 16^0) = 53
    	//print 58, 10 = (int)5 + (char)5, 後面的5 型態為char, '5'的Unicode 為53, 58 = 53 + 5 
    	System.out.println(5 + "5");
    	//print 55, 10 = (int)5 + (String)5, 後面的5, 型態為String
    }
}
