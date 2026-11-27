package abstractclasses;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Design patterns: Singleton, Factory, Observer, Strategy and MVC.
// All are built on interfaces and polymorphism.
public class DesignPatterns {

	// Singleton
	public static final class Settings {
		private static final Settings INSTANCE = new Settings();
		private Settings() {
			System.out.println("Settings created");
		}
		public static Settings getInstance() { return INSTANCE; }
	}

	// Factory
	interface Shape { double area(); }

	static class Square implements Shape {    // area: a * a
		private double a;
		Square(double a) { this.a = a; }
		public double area() { return a * a; }
	}

	static class Circle implements Shape {    // area: pi r^2
		private double r;
		Circle(double r) { this.r = r; }
		public double area() { return Math.PI * r * r; }
	}

	static class ShapeFactory {
		static Shape create(String kind, double size) {
			switch (kind.toLowerCase(Locale.ROOT)) {
				case "square": return new Square(size);
				case "circle": return new Circle(size);
				default:       return null;  // unknown kind
			}
		}
	}

	// Observer
	interface Observer { void update(int degrees); }

	static class Station {
		private final List<Observer> list = new ArrayList<>();
		void add(Observer g) { list.add(g); }
		void setTemp(int d) {
			for (Observer g : list) g.update(d);
		}
	}

	// Strategy
	interface Discount { double apply(double amount); }

	static class StudentDiscount implements Discount {
		public double apply(double amount) { return amount * 0.90; }
	}

	static class Checkout {
		private final Discount strategy;
		Checkout(Discount strategy) { this.strategy = strategy; }
		double due(double amount) {
			return strategy.apply(amount);
		}
	}

	// MVC (Model-View-Controller)
	static class Student {                // model
		private final String name;
		Student(String name) { this.name = name; }
		String getName() { return name; }
	}

	static class StudentView {            // view
		void show(String name) {
			System.out.println("Student: " + name);
		}
	}

	static class StudentController {      // controller
		private final Student model;
		private final StudentView view;
		StudentController(Student model, StudentView view) {
			this.model = model;
			this.view = view;
		}
		void update() {
			view.show(model.getName());
		}
	}

	public static void main(String[] args) {
		// Singleton: the object is created at the first getInstance() call
		System.out.println("main started");
		Settings a = Settings.getInstance();
		Settings b = Settings.getInstance();
		System.out.println(a == b);
		// main started
		// Settings created
		// true

		// Factory
		Shape s = ShapeFactory.create("Square", 3);
		System.out.println(s.area());    // 9.0
		Shape u = ShapeFactory.create("triangle", 2);
		System.out.println(u == null);   // true

		// Observer Pattern: Code Tracing
		Station st = new Station();
		st.add(d -> System.out.println("Display: " + d + " °C"));
		st.add(d -> { if (d > 30) System.out.println("Alert: hot!"); });
		st.setTemp(25);
		st.setTemp(34);
		// Display: 25 °C
		// Display: 34 °C
		// Alert: hot!

		// Strategy
		Checkout k = new Checkout(new StudentDiscount());
		System.out.println(k.due(250));   // 225.0

		// Strategy Pattern: Code Tracing
		Checkout student = new Checkout(t -> t * 0.90);
		Checkout promo = new Checkout(t -> t >= 200 ? t - 50 : t);
		System.out.println(student.due(250));    // 225.0
		System.out.println(promo.due(250));      // 200.0
		System.out.println(promo.due(120));      // 120.0
		// fixed strategy: Checkout tested alone
		System.out.println(new Checkout(t -> 7).due(100));   // 7.0

		// MVC
		Student m = new Student("Ayşe");
		StudentView g = new StudentView();
		StudentController d =
			new StudentController(m, g);
		d.update();  // Student: Ayşe   (g.show(m.getName()))
	}
}

/* Expected output:
main started
Settings created
true
9.0
true
Display: 25 °C
Display: 34 °C
Alert: hot!
225.0
225.0
200.0
120.0
7.0
Student: Ayşe
*/
