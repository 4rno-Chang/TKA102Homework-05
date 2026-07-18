package hw5;

public class Ex4MyRectangleMain {
	public static void main() {
		Ex4MyRectangle rec1 = new Ex4MyRectangle();
		rec1.setWidth(10.0);
		rec1.setDepth(20.0);
		System.out.println(rec1.getArea());
		
		Ex4MyRectangle rec2 = new Ex4MyRectangle(10.0, 20.0);
		System.out.println(rec2.getArea());
	}
}
