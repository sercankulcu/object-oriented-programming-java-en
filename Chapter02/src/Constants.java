// Named constants: public static final. A constant cannot be reassigned;
// a double expression is not converted to float automatically.
public class Constants {
	public static final double PI = 3.14159;
	public static final int DAYS_IN_WEEK = 7;

	public static void main(String[] args) {
		double r = 2.0;
		double area = PI * r * r;
		System.out.println("Area: " + area);  // Area: 12.56636
		int days = 4 * DAYS_IN_WEEK;
		System.out.println(days + " days");   // 28 days

		// compile error: PI = 3.14;
		// error: cannot assign a value to static final variable PI
		// compile error: float area = PI * r * r;
		// error: incompatible types: possible lossy conversion from double to float
		float areaF = (float) (PI * r * r);
		System.out.println(areaF);            // 12.56636
	}
}

/* Expected output:
Area: 12.56636
28 days
12.56636
*/
