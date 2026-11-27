package abstractclasses;

// Sample problems: rules of abstract classes and interfaces (does it compile?)
// and inheriting a default method (what is the output?).
public class SampleProblems {

	// (a) Compiles: an abstract class without abstract methods is valid
	abstract static class A {
		void f() { System.out.println("f"); }
	}

	// (b) class B { abstract void g(); }
	// compile error: B is not abstract and does not override abstract method g() in B

	// (c) Compiles, but I.X++ does not
	interface I { int X = 1; }
	// ...  I.X++;
	// compile error: cannot assign a value to static final variable X

	// (d) interface J { void h(); }
	//     class C implements J { void h() { } }
	// compile error: h() in C cannot implement h() in J
	//   attempting to assign weaker access privileges; was public
	interface J { void h(); }
	static class C implements J { public void h() { System.out.println("C.h"); } }

	// (e) Compiles: E is abstract too, so it need not write k()
	abstract static class D { abstract void k(); }
	abstract static class E extends D { }

	// Sample Problems (2)
	interface Noisy {
		default String sound() { return "..."; }
	}

	abstract static class Animal implements Noisy {
		Animal() { System.out.print("A "); }
		abstract String name();
	}

	static class Cat extends Animal {
		Cat() { System.out.print("C "); }
		String name() { return "cat"; }
		public String sound() { return "meow"; }
	}

	static class Fish extends Animal {
		String name() { return "fish"; }
	}

	public static void main(String[] args) {
		// new A(); new E();  compile error: cannot instantiate an abstract class
		new A() { }.f();                // f   (with an anonymous subclass)
		System.out.println(I.X);        // 1
		new C().h();                    // C.h
		new E() { void k() { System.out.println("k"); } }.k();   // k

		Animal[] d = { new Cat(), new Fish() };
		System.out.println();
		for (Animal h : d)
			System.out.println(h.name() + ": " + h.sound());
		// A C A
		// cat: meow
		// fish: ...

		// Noisy s = new Fish(); s.name();
		// compile error: cannot find symbol (Noisy knows only sound())
	}
}

/* Expected output:
f
1
C.h
k
A C A
cat: meow
fish: ...
*/
