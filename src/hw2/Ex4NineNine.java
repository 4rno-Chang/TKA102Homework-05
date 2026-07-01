package hw2;

public class Ex4NineNine {
	public static void NineForWhile(){
		for(int i = 1; i <= 9; i++) {
    		int j = 0;
    		while(j++ < 9) {
    			System.out.print(i + "*" + j + "=" + i * j + "\t");
    		}
    		System.out.println();
    	}
	}
	
	public static void NineForDo() {
		for(int i = 1; i <= 9; i++) {
    		int j = 1;
    		do {
    			System.out.print(i + "*" + j + "=" + i * j + "\t");
    		}while(j++ < 9);
    		System.out.println();
    	}
	}
	
	public static void NineWhileDo() {
		int i = 0, j = 1;
    	while(i++ < 9) {
    		do {
    			System.out.print(i + "*" + j + "=" + i * j + "\t");
    		}while(j++ < 9);
    		System.out.println();
    		j = 1;
    	}
	}
	public static void main(String[] args) {
		NineForWhile();
		System.out.println("========================================================================");
		NineForDo();
		System.out.println("========================================================================");
		NineWhileDo();
	}

}
