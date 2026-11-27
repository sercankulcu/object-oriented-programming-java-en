package polymorphism;

import polymorphism.ExampleHierarchy.Animal;
import polymorphism.ExampleHierarchy.Cat;
import polymorphism.ExampleHierarchy.Dog;

// Sample problems: calling a subclass method from superclass code, cast rules,
// and overloading and overriding working together.
public class SampleProblems {

	// Sample Problem 1
	static class A {
		void print() {
			System.out.println("A.print");
		}

		void call() {
			print(); // this.print()
		}
	}

	static class B extends A {
		@Override
		void print() {
			System.out.println("B.print");
		}
	}

	// Sample Problem 3
	static class Parent {
		void f(Object o) {
			System.out.println("Parent.f(Object)");
		}

		void f(String s) {
			System.out.println("Parent.f(String)");
		}
	}

	static class Child extends Parent {
		@Override
		void f(Object o) {
			System.out.println("Child.f(Object)");
		}
	}

	// Sample Problem 4
	static class Parent4 {
		static class Parent {
			Parent() { show(); }
			void show() { System.out.println("Parent"); }
		}
		static class Child extends Parent {
			private int[] arr = {1, 2, 3};
			@Override void show() {
				System.out.println(arr == null
					? "no arr" : "length " + arr.length);
			}
		}
	}

	public static void main(String[] args) {
		// Problem 1
		A a = new B();
		a.call();           // B.print
		new A().call();     // A.print

		// Inheritance and Polymorphism
		A objA = new B(); // B behaves like A
		B objB = (B) objA; // valid, but
						   // use it carefully
		objB.print();       // B.print

		// Problem 2: does it compile, does it run?
		Animal h = new Cat();
		// Cat k1 = h;               // (1) compile error: incompatible types
		Cat k2 = (Cat) h;            // (2) no problem
		System.out.println(k2 == h); // true
		try {
			Dog k3 = (Dog) h;         // (3) run-time error
			k3.bark();
		} catch (ClassCastException e) {
			System.out.println("(3) ClassCastException");   // (3) ClassCastException
		}
		// h.scratch();              // (4) compile error: cannot find symbol
		((Cat) h).scratch();         // (5) Cat scratches
		Object o = new Dog();
		// o.makeSound();            // (6) compile error: Object has no makeSound()
		((Animal) o).makeSound();    // (7) Woof woof!

		// Problem 3
		Parent u = new Child();
		Object o3 = "hello";
		u.f(o3);            // Child.f(Object)
		u.f("hello");       // Parent.f(String)

		// Problem 4
		new Parent4.Child();             // no arr
		new Parent4.Child().show();      // no arr
										 // length 3
	}
}

/* Expected output:
B.print
A.print
B.print
true
(3) ClassCastException
Cat scratches
Woof woof!
Child.f(Object)
Parent.f(String)
no arr
no arr
length 3
*/
