// The helper tested by PropertyTest: reverses a text.
// Only the TextUtils.reverse call is on the slide; the body was added here.
public class TextUtils {
	public static String reverse(String s) {
		return new StringBuilder(s).reverse().toString();
	}

	public static void main(String[] args) {
		System.out.println(reverse("java"));           // avaj
		System.out.println(reverse(reverse("java")));  // java
	}
}

/* Expected output:
avaj
java
*/
