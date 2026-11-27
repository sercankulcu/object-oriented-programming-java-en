import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// IllegalArgumentException: rejecting an invalid argument in our own methods
// and examples where the Java library throws the same exception.
public class InvalidArgument {
	private int age;
	private String name;

	public void setAge(int age) {
		if (age < 0) {
			throw new IllegalArgumentException("Age cannot be negative");
		}
		this.age = age;
	}
	public void setName(String name) {
		if (name.length() < 3) {
			throw new IllegalArgumentException("Min 3 characters");
		}
		this.name = name;
	}

	public static void main(String[] args) {
		InvalidArgument g = new InvalidArgument();
		g.setAge(20);
		g.setName("Ali");
		System.out.println(g.name + " " + g.age);   // Ali 20

		try {
			g.setAge(-5);
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: Age cannot be negative
		}
		try {
			g.setName("Al");
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: Min 3 characters
		}
		int[] numbers = {1, 2, 3};
		try {
			Arrays.copyOfRange(numbers, 5, 2);
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: 5 > 2
		}
		try {
			List<Integer> list = new ArrayList<>(-1);
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: Illegal Capacity: -1
		}
		try {
			File file = new File(URI.create("http://example.com/a.txt"));
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException: URI scheme is not "file"
		}
		Runnable task = () -> System.out.println("task");
		Thread thread = new Thread(task);
		try {
			thread.setPriority(11);
		} catch (IllegalArgumentException e) {
			System.out.println(e);   // java.lang.IllegalArgumentException
		}
	}
}

/* Expected output:
Ali 20
java.lang.IllegalArgumentException: Age cannot be negative
java.lang.IllegalArgumentException: Min 3 characters
java.lang.IllegalArgumentException: 5 > 2
java.lang.IllegalArgumentException: Illegal Capacity: -1
java.lang.IllegalArgumentException: URI scheme is not "file"
java.lang.IllegalArgumentException
*/
