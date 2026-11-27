package objectsclasses;

// Default constructor: in a class with no constructor the fields get
// their default values (0, 0.0, false, null character, null).
public class Defaults {

	static class Point3 {
		int x;
		double weight;
		boolean visible;
		char letter;
		String name;
	}

	public static void main(String[] args) {
		Point3 n = new Point3();   // default constructor
		System.out.println(n.x + " " + n.weight);       // 0 0.0
		System.out.println(n.visible + " " + n.name);   // false null
		System.out.println((int) n.letter);             // 0
	}
}

/* Expected output:
0 0.0
false null
0
*/
