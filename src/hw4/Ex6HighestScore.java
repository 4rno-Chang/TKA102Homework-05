package hw4;

public class Ex6HighestScore {

	public static void main(String[] args) {
		int[][] scoreList = {
				{10, 35, 40, 100, 90, 85, 75, 70},
				{37, 75, 77, 89, 64, 75, 70, 95},
				{100, 70, 79, 90, 75, 70, 79, 90},
				{77, 95, 70, 89, 60, 75, 85, 89},
				{98, 70, 89, 90, 75, 90, 89, 90},
				{90, 80, 100, 75, 50, 20, 99, 75}
		};
		int[] highestCountPerStudent = new int[8];
		
		for(int i = 0; i<scoreList.length; i++) {
			int max = scoreList[i][0];
			for(int j = 0 ; j < scoreList[i].length; j++) {
				if(scoreList[i][j] > max) {
					max = scoreList[i][j];
//					highestCountPerStudent[j] ++;
					
				}
//				System.out.println(max);
				
			}
			for(int j=0; j<scoreList[i].length; j++)
				if(max == scoreList[i][j])
					highestCountPerStudent[j] ++;
		}
		
		for(int i = 0; i<highestCountPerStudent.length; i++)
			System.out.println(highestCountPerStudent[i]);
	}

}
