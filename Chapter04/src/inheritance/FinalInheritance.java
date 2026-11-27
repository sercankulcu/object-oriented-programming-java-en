package inheritance;

// Restricting inheritance with final: a final method cannot be
// overridden, a subclass cannot be derived from a final class.
public class FinalInheritance {

	static class Animal {
		public final void breathe() {
			System.out.println("Breathing");
		}
	}

	static class Cat extends Animal {
		// public void breathe() { ... }
		// compile error: breathe() in Cat cannot override
		//   breathe() in Animal
		//   overridden method is final
	}

	static final class Fixed {
		int value() { return 42; }
	}

	// class Test extends Fixed { }
	// compile error: cannot inherit from final Fixed
	static class Test { }

	public static void main(String[] args) {
		new Cat().breathe();                      // Breathing  (the final version of Animal)
		System.out.println(new Fixed().value());  // 42
		System.out.println(new Test() instanceof Object);   // true
	}
}

/* Expected output:
Breathing
42
true
*/
