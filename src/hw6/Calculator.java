package hw6;

public class Calculator {
	private int x;
	private int y;

	public Calculator() {
	}

	public int getX(int x) {
		return this.x;
	}

	public int getY(int y) {
		return this.y;
	}

	public void setX(String scnInput) throws CalException {
		try {
			this.x = Integer.parseInt(scnInput);
		} catch (NumberFormatException e) {
			throw new CalException("格式不正確");
		}

	}

	public void setY(String scnInput) throws CalException {
		try {
			this.y = Integer.parseInt(scnInput);
		} catch (NumberFormatException e) {
			throw new CalException("格式不正確");
		}
		
		if(this.y < 0)
			throw new CalException("y為負值, 回傳結果不為整數");
	}

	public int power() throws CalException {
		if (x == 0 && y == 0) {
			throw new CalException("0的0次方無意義");
		} else
			return (int)Math.pow(x, y);
	}
}
