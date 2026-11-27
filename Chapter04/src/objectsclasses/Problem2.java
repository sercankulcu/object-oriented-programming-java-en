package objectsclasses;

// Sample problem 2: reference assignment shares the same object;
// == compares references, not values.
public class Problem2 {

	static class Box { int value; }

	public static void main(String[] args) {
		Box k1 = new Box();
		k1.value = 5;
		Box k2 = k1;
		k2.value = 9;
		Box k3 = new Box();
		k3.value = 9;
		System.out.println(k1.value);     // 9
		System.out.println(k1 == k2);     // true
		System.out.println(k2 == k3);     // false
	}
}

/* Expected output:
9
true
false
*/
