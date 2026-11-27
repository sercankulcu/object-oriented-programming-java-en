package objectsclasses;

// The this keyword: when this is forgotten, the parameter shadows the
// field, the assignment goes to the parameter itself and the field stays null.
public class Shadow {
	private String name;

	public Shadow(String name) {
		name = name;            // this was forgotten!
	}

	public static void main(String[] args) {
		Shadow s = new Shadow("Ali");
		System.out.println(s.name);   // null
	}
}

/* Expected output:
null
*/
