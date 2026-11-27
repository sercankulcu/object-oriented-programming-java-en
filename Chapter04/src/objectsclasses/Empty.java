package objectsclasses;

// null and NullPointerException: accessing a field of a null
// reference throws an error at run time.
public class Empty {
	String name;

	public static void main(String[] args) {
		Empty b = null;
		try {
			System.out.println(b.name.length());
		} catch (NullPointerException e) {
			// java.lang.NullPointerException: Cannot read field "name" because "<local1>" is null
			System.out.println(e);
		}
	}
}

/* Expected output:
java.lang.NullPointerException: Cannot read field "name" because "<local1>" is null
*/
