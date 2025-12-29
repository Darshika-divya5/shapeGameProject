package ShapeGameProject;

public interface shape {
	//java 8 feature: default method() 
	default void rotate() {
		System.out.println("The shape is rotating");
		move();
	}
	default void resize() {
		System.out.println("The shape is resizing");
		move();
	}
	default void display() {
		System.out.println("Displaying the shape");
		move();
	}
	//java 9 feature: private method()
	private void move() {
		System.out.println("The shape is moving");
	}
	private static void printDetails() {
		System.out.println("Printing the shape details");
	}
	//java 8 feature: static method()
	public static void test() {
		System.out.println("Test shape");
		printDetails();
	}
	public static void info() {
		System.out.println("This is a shape");
		printDetails();
	}
	

}
