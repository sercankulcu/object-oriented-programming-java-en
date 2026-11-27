// Local and Global Scope: a class field is visible everywhere, a block variable only inside its block.
public class InnerScope {
	static int globalVar = 10; // global (class field)
	static void method() {
		int outerVar = 10;       // local scope
		{
			int innerVar = 5;
			// outerVar and innerVar are accessible here
			System.out.println(outerVar + innerVar
					+ globalVar);                        // 25
		}
		// innerVar does NOT exist here
	}
	public static void main(String[] args) {
		method();
	}
}

/* Expected output:
25
*/
