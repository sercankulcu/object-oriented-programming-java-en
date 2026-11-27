// Different Types Should Not Be Compared: an int and a String cannot be compared with ==;
// convert them to the same type first.
public class TypeComparison {
	public static void main(String[] args) {
		int number = 5;
		String text = "5";
		// compile error: boolean b = number == text;
		// error: bad operand types for binary operator '=='
		System.out.println(Integer.parseInt(text) == number);          // true
		System.out.println(text.equals(String.valueOf(number)));       // true
		System.out.println(text.equals(number));                       // false
	}
}

/* Expected output:
true
true
false
*/
