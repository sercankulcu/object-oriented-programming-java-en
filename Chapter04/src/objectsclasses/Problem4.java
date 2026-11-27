package objectsclasses;

// Sample problem 4: a method receives a copy of the reference; it can
// change the object but not the caller's variable.
public class Problem4 {

	static class Box { int value; }

	static void change(Box k) {
		k.value = 100;
		k = new Box();
		k.value = 7;
	}

	public static void main(String[] args) {
		Box x = new Box();
		x.value = 1;
		change(x);
		System.out.println(x.value);   // 100
	}
}

/* Expected output:
100
*/
