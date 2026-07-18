package hw5;

public class Ex4MyRectangle {
	private double width;
	private double depth;

	public Ex4MyRectangle(){
		
	}
	public Ex4MyRectangle(double width, double depth){
		setWidth(width);
		setDepth(depth);
	}
	public void setWidth(double width) {
		this.width = width;
	}
	public void setDepth(double depth) {
		this.depth = depth;
	}
	public double getArea() {
		return width * depth;
	}
}
