// Bytecode: the compiled form of these two methods can be seen with "javap -c BytecodeExample"
// (the args parameter keeps the local variable numbers the same as in main).
// The JVM is a stack machine.
public class BytecodeExample {

	// Bytecode Example (local 0 args, local 1 x; main's code in the slides):
	// 0: iconst_5
	// 1: istore_1
	// 2: getstatic     #7    // System.out
	// 5: iload_1
	// 6: invokevirtual #13   // println(int)
	// 9: return
	static void example(String[] args) {
		int x = 5;
		System.out.println(x);  // 5
	}

	// Bytecode Stack: Code Tracing
	// iconst_5        // push 5 onto the stack
	// istore_1        // a = 5
	// bipush 7        // push 7 onto the stack
	// istore_2        // b = 7
	// iload_1         // load a
	// iload_2         // load b
	// iadd            // add
	// istore_3        // sum = 12
	// getstatic       // System.out
	// iload_3         // load sum
	// invokevirtual   // println(int)
	// return
	static void stack(String[] args) {
		int a = 5;
		int b = 7;
		int sum = a + b;
		System.out.println(sum);  // 12
	}

	public static void main(String[] args) {
		example(args);
		stack(args);
	}
}

/* Expected output:
5
12
*/
