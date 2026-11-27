package objectsclasses;

// Field declarations: instance, class (static) and constant (final)
// fields, and access modifiers.
public class Fields {
	public int a;                         // public
	int b = 1, c = 2;                     // default (package)
	private double x;                     // private
	private static int xx;                // static, private
	public static int y;                  // static, public
	public final int CONST1 = 5;          // cannot change
	private static final int CONST2 = 6;  // static constant

	static class Book {
		// Instance fields
		private String title;
		private String author;
		private int pageCount;
		// Class field
		private static int bookCount;
		// a final field (constant)
		public static final double PI = 3.14159265359;
	}

	public static void main(String[] args) {
		Book k = new Book();
		System.out.println(k.title + " " + k.author + " " + k.pageCount);  // null null 0
		System.out.println(Book.bookCount + " " + Book.PI);                // 0 3.14159265359

		Fields n = new Fields();
		System.out.println(n.a + " " + n.b + " " + n.c + " " + n.x);         // 0 1 2 0.0
		System.out.println(xx + " " + y + " " + n.CONST1 + " " + CONST2);    // 0 0 5 6
	}
}

/* Expected output:
null null 0
0 3.14159265359
0 1 2 0.0
0 0 5 6
*/
