package inheritance;

import java.util.Objects;

// == and equals: == compares references, equals compares content.
// equals is written in two ways: with instanceof (Point) and with getClass (Person).
public class EqualsMethod {

	static class Point {
		private int x, y;
		Point(int x, int y) {
			this.x = x; this.y = y;
		}

		public boolean equals(Object obj) {
			if (obj instanceof Point) {
				// obj is a Point object;
				// cast and compare
				Point other = (Point) obj;
				return x == other.x && y == other.y;
			} else {
				// obj is not a Point;
				// it cannot be equal
				return false;
			}
		}

		// hashCode is written together with equals (see HashCodeMethod)
		@Override public int hashCode() {
			return Objects.hash(x, y);
		}
	}

	public static class Person {
		private String name;
		private int age;

		public Person(String name, int age) {
			this.name = name;
			this.age = age;
		}

		@Override
		public boolean equals(Object obj) {
			// equal if the same reference
			if (this == obj) return true;
			// null or a different class: not equal
			if (obj == null
					|| getClass() != obj.getClass())
				return false;
			// compare the fields
			Person person = (Person) obj;
			return age == person.age
				   && name.equals(person.name);
		}

		// hashCode is written together with equals (see HashCodeMethod)
		@Override public int hashCode() {
			return Objects.hash(name, age);
		}
	}

	public static void main(String[] args) {
		// == and equals trace
		Person p1 = new Person("Ali", 25);
		Person p2 = new Person("Ali", 25);
		Person p3 = p1;
		System.out.println(p1 == p2);          // false
		System.out.println(p1 == p3);          // true
		System.out.println(p1.equals(p2));     // true

		// Writing the equals method
		Point a = new Point(3, 4);
		Point b = new Point(3, 4);
		System.out.println(a == b);            // false
		System.out.println(a.equals(b));       // true
		System.out.println(a.equals("3,4"));   // false
		System.out.println(a.equals(null));    // false

		// equals(): code tracing
		Person m1 = new Person("Ali", 20);
		Person m2 = new Person("Ali", 20);
		Person m3 = new Person("Ali", 21);
		System.out.println(m1.equals(m2));     // true
		System.out.println(m1.equals(m3));     // false
		System.out.println(m1.equals(null));   // false
	}
}

/* Expected output:
false
true
true
false
true
false
false
true
false
false
*/
