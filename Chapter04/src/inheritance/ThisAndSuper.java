package inheritance;

// this(...) and super(...): constructors call each other in a chain.
// Initialization order: static blocks once, then fields and constructor for each object.
public class ThisAndSuper {

	static class Employee {
		private String name;  private double salary;
		Employee(String name) {
			this(name, 20000.0);
			System.out.println("Employee(String)");
		}
		Employee(String name, double salary) {
			this.name = name;  this.salary = salary;
			System.out.println("Employee(String, double)");
		}
		double getSalary() { return salary; }
		String getName() { return name; }
	}

	static class Manager extends Employee {
		private double bonus;
		Manager(String name) {
			this(name, 5000.0);
			System.out.println("Manager(String)");
		}
		Manager(String name, double bonus) {
			super(name);
			this.bonus = bonus;
			System.out.println("Manager(String, double)");
		}
		double income() { return getSalary() + bonus; }
	}

	// Initialization Order: Code Tracing
	static class Parent {
		static { System.out.println("Parent static"); }
		int a = value("Parent field");
		Parent() { System.out.print("Parent(), "); }
		static int value(String s) {
			System.out.print(s + ", ");
			return 1;
		}
	}

	static class Child extends Parent {
		static { System.out.println("Child static"); }
		int b = value("Child field");
		Child() { System.out.println("Child()"); }
	}

	public static void main(String[] args) {
		Manager y = new Manager("Ayşe");
		System.out.println(y.income());
		// Employee(String, double)
		// Employee(String)
		// Manager(String, double)
		// Manager(String)
		// 25000.0

		new Child();
		new Child();
		// Parent static
		// Child static
		// Parent field, Parent(), Child field, Child()
		// Parent field, Parent(), Child field, Child()
	}
}

/* Expected output:
Employee(String, double)
Employee(String)
Manager(String, double)
Manager(String)
25000.0
Parent static
Child static
Parent field, Parent(), Child field, Child()
Parent field, Parent(), Child field, Child()
*/
