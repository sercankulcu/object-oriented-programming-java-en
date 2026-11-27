// Index Out of Bounds Error: first checked access, then unchecked access.
// The ArrayIndexOutOfBoundsException thrown by the unchecked access is caught and its message printed.
public class OutOfBounds {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int index = 5;
		// Checking the array length
		if (index >= 0 && index < arr.length) {
			int value = arr[index];
			System.out.println("Value: " + value);
		} else {
			System.out.println("Invalid index: " + index);    // Invalid index: 5
		}
		// Unchecked access:
		try {
			System.out.println(arr[index]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
			// java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
		}
	}
}

/* Expected output:
Invalid index: 5
java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
*/
