package objectsclasses;

// Kinds of classes: utility and final class, singleton,
// abstract class, sealed interface and application class.
public class Kinds {           // application class

	static final class Utils {             // utility and final class
		private Utils() { }         // no instances
		static int square(int x) { return x * x; }
	}

	static class Settings {                   // singleton
		private static final Settings INSTANCE = new Settings();
		private Settings() { }
		static Settings get() { return INSTANCE; }
	}

	abstract static class Shape {            // abstract class
		abstract double area();
	}

	// sealed (Java 17+)
	sealed interface Move permits Walk, Run { }
	static final class Walk implements Move { }
	static final class Run implements Move { }

	public static void main(String[] args) {
		System.out.println(Utils.square(7));                       // 49
		System.out.println(Settings.get() == Settings.get());      // true
		Move m = new Run();
		System.out.println(m instanceof Walk);                     // false
	}
}

/* Expected output:
49
true
false
*/
