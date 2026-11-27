package polymorphism;

// Calling an overridable method from a constructor: the superclass constructor runs the
// subclass method before the subclass fields are assigned (text is still null).
public class CallFromConstructor {

	static class Component {
		Component() {
			System.out.println("Building Component");
			draw();
		}
		void draw() { System.out.println("empty"); }
	}

	static class Label extends Component {
		private String text = "Hello";
		Label() { System.out.println("Label built"); }
		@Override void draw() {
			System.out.println("Label: " + text);
		}
	}

	// if text.length() were used inside draw()
	static class Crash {
		static class Component {
			Component() { draw(); }
			void draw() { }
		}
		static class Label extends Component {
			private String text = "Hello";
			@Override void draw() {
				System.out.println(text.length());
			}
		}
	}

	public static void main(String[] args) {
		Label e = new Label();
		e.draw();
		// Building Component
		// Label: null
		// Label built
		// Label: Hello

		try {
			new Crash.Label();
		} catch (NullPointerException ex) {
			System.out.println("java.lang.NullPointerException: " + ex.getMessage());
			// java.lang.NullPointerException: Cannot invoke "String.length()" because "this.text" is null
		}
	}
}

/* Expected output:
Building Component
Label: null
Label built
Label: Hello
java.lang.NullPointerException: Cannot invoke "String.length()" because "this.text" is null
*/
