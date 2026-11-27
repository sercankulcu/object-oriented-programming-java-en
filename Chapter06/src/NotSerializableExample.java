import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// NotSerializableException: writing an object that is not Serializable.
// Fix: the class implements Serializable.

class Point {               // not Serializable
	int x = 3, y = 4;
}

public class NotSerializableExample {

	// The fixed version (a nested class so the name does not clash)
	static class Fixed {
		static class Point implements Serializable {
			private static final long serialVersionUID = 1L;
			int x = 3, y = 4;
		}
	}

	public static void main(String[] args) {
		try (ObjectOutputStream outputStream =
				new ObjectOutputStream(new ByteArrayOutputStream())) {
			// Try to serialize the object with ObjectOutputStream
			Point notSerializableObj = new Point();
			outputStream.writeObject(notSerializableObj);
		} catch (NotSerializableException e) {
			System.out.println(e);   // java.io.NotSerializableException: Point
		} catch (IOException e) {
			System.out.println("Other I/O error: " + e);
		}

		try (ObjectOutputStream outputStream =
				new ObjectOutputStream(new ByteArrayOutputStream())) {
			outputStream.writeObject(new Fixed.Point());
			System.out.println("Serializable Point written");   // Serializable Point written
		} catch (IOException e) {
			System.out.println("Other I/O error: " + e);
		}
	}
}

/* Expected output:
java.io.NotSerializableException: Point
Serializable Point written
*/
