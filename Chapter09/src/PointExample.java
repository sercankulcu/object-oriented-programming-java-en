import java.awt.Point;

// java.awt.Point: coordinates, distance, setLocation and translate.
public class PointExample {
	public static void main(String[] args) {
		Point point = new Point(30, 40);
		double xCoordinate = point.getX();
		double yCoordinate = point.getY();
		System.out.println(xCoordinate + " " + yCoordinate);  // 30.0 40.0
		System.out.println(point.x + " " + point.y);          // 30 40
		System.out.println(point.distance(0, 0));             // 50.0
		point.setLocation(60, 80);
		System.out.println(point);                            // java.awt.Point[x=60,y=80]
		point.translate(5, -10);   // 5 to the right, 10 up
		System.out.println(point);                            // java.awt.Point[x=65,y=70]
		System.out.println(Point.distance(0, 0, 3, 4));       // 5.0
	}
}

/* Expected output:
30.0 40.0
30 40
50.0
java.awt.Point[x=60,y=80]
java.awt.Point[x=65,y=70]
5.0
*/
