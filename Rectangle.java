package ShapeGameProject;

public class Rectangle implements TwoDShape{
	double length;
	double width;
	
	Rectangle(double length, double width) {
		if(length>0 && width>0) {
			this.length =length;
			this.width =width;
		}
		else if(length <0 && width <0) {
			System.out.println("Length and Width must be positive.");
			}
		else if(length<0) {
			System.out.println("Length must be positive.");
			this.width=width;
		}
		else if(width<0) {
			System.out.println("Width must be positive.");
			this.length=length;
		}
	}
	
	@Override
	public double getArea() {
		return length*width;
	}
	
	@Override
	public double getPerimeter() {
		return 2*(length+width);
	}
	

}
