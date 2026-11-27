package objectsclasses;

// Sample problem 5: a record's equals compares content, == compares
// references; equals is always safe for Integer.
public class Problem5 {

	record Money(int lira) { }

	public static void main(String[] args) {
		Money p1 = new Money(10);
		Money p2 = new Money(10);
		Integer i1 = 1000, i2 = 1000;
		System.out.println(p1.equals(p2));   // true
		System.out.println(p1 == p2);        // false
		System.out.println(i1.equals(i2));   // true
		System.out.println(p1);              // Money[lira=10]
	}
}

/* Expected output:
true
false
true
Money[lira=10]
*/
