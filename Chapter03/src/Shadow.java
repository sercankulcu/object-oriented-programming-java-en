// Name Clash: a local variable shadows a class field of the same name; Shadow.value reaches the field.
public class Shadow {
	static int value = 10;  // class field
	static void show() {
		int value = 5;      // shadows the field
		System.out.println(value);            // 5
		System.out.println(Shadow.value);     // 10
	}
	public static void main(String[] args) {
		show();
		System.out.println(value);            // 10
	}
}

/* Expected output:
5
10
10
*/
