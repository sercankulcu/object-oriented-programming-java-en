// try-with-resources: AutoCloseable resources are closed automatically before the catch,
// in the reverse order of opening.
public class ResourceExamples {

	static class Resource implements AutoCloseable {
		private String name;
		Resource(String name) {
			this.name = name;
			System.out.println(name + " opened");
		}
		void use(int x) {
			System.out.println(name + " in use");
			int s = 10 / x;
		}
		@Override
		public void close() {
			System.out.println(name + " closed");
		}
	}

	// try-with-resources
	static void singleResource() {
		try (Resource r = new Resource("file")) {
			r.use(0);
		} catch (ArithmeticException e) {
			System.out.println("Error: " + e.getMessage());
		}
		// file opened, file in use, file closed, Error: / by zero
	}

	// try-with-resources: Code Trace
	static void twoResources() {
		try (Resource a = new Resource("file");
			 Resource b = new Resource("net")) {
			b.use(0);
			System.out.println("try end");
		} catch (ArithmeticException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			System.out.println("finally");
		}
		// file opened, net opened, net in use, net closed,
		// file closed, Error: / by zero, finally
	}

	public static void main(String[] args) {
		singleResource();
		twoResources();
	}
}

/* Expected output:
file opened
file in use
file closed
Error: / by zero
file opened
net opened
net in use
net closed
file closed
Error: / by zero
finally
*/
