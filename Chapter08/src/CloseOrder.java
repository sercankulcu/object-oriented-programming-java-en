// try-with-resources: resources are closed in the reverse order of opening, then catch and finally run.
class Res implements AutoCloseable {
	String name;
	Res(String name) { this.name = name; System.out.println(name + " opened"); }
	public void close() { System.out.println(name + " closed"); }
}
public class CloseOrder {
	@SuppressWarnings("try")   // a and b are not used in the body: on purpose
	public static void main(String[] args) {
		try (Res a = new Res("A"); Res b = new Res("B")) {
			System.out.println("block running");
			throw new IllegalStateException("error!");
		} catch (IllegalStateException e) {
			System.out.println("caught: " + e.getMessage());
		} finally { System.out.println("finally"); }
		// A opened
		// B opened
		// block running
		// B closed
		// A closed
		// caught: error!
		// finally
	}
}

/* Expected output:
A opened
B opened
block running
B closed
A closed
caught: error!
finally
*/
