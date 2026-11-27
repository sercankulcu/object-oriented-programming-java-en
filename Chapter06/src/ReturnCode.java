// Two ways to report an error: a return code such as -1 (if it is not checked,
// it blows up somewhere else) and throwing an exception (it cannot be ignored).
public class ReturnCode {

	// Return Code: -1
	public static int indexOf(String[] names, String name) {
		for (int i = 0; i < names.length; i++) {
			if (names[i].equals(name)) {
				return i;
			}
		}
		return -1;
	}

	// Use Exceptions
	public static int find(String[] names, String name) {
		for (int i = 0; i < names.length; i++) {
			if (names[i].equals(name)) {
				return i;
			}
		}
		throw new IllegalArgumentException("Not found: " + name);
	}

	public static void main(String[] args) {
		String[] names = {"Ali", "Ayse", "Can"};
		System.out.println(indexOf(names, "Can"));   // 2
		int k = indexOf(names, "Ece");   // k = -1
		try {
			System.out.println(names[k]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);   // java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 3
		}

		try {
			System.out.println(find(names, "Ece"));
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());   // Error: Not found: Ece
		}
	}
}

/* Expected output:
2
java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 3
Error: Not found: Ece
*/
