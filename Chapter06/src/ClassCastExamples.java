import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// ClassCastException: a wrong type cast; raw collections leave the error
// to run time. instanceof and generics prevent it.
// Note: raw types are what the slides show on purpose; -Xlint gives rawtypes/unchecked warnings.
public class ClassCastExamples {

	static void examples() {
		Object obj = "Hello";
		Integer number;
		try {
			number = (Integer) obj;
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());   // class java.lang.String cannot be cast to class java.lang.Integer (...)
		}
		ArrayList list = new ArrayList();
		list.add("Hello");
		try {
			number = (Integer) list.get(0);
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());   // class java.lang.String cannot be cast to class java.lang.Integer (...)
		}
		Map map = new HashMap();
		map.put("key", "Value");
		Integer value;
		try {
			value = (Integer) map.get("key");
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());   // class java.lang.String cannot be cast to class java.lang.Integer (...)
		}
		Set set = new HashSet();
		set.add("Hello");
		try {
			value = (Integer) set.iterator().next();
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());   // class java.lang.String cannot be cast to class java.lang.Integer (...)
		}
		Object[] objArray = new String[5];
		try {
			Integer[] intArray = (Integer[]) objArray;
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());   // class [Ljava.lang.String; cannot be cast to class [Ljava.lang.Integer; (...)
		}
	}

	// Preventing with instanceof
	static void preventWithInstanceof() {
		Object obj = "Hello";
		if (obj instanceof Integer) {
			Integer num = (Integer) obj;
			System.out.println("Number: " + num);
		} else {
			System.out.println("obj is not an Integer");   // obj is not an Integer
		}

		if (obj instanceof Integer num) {
			System.out.println("Number: " + num);
		}

		ArrayList<String> list = new ArrayList<>();
		list.add("Hello");
		// Integer n = (Integer) list.get(0);
		// compile error: incompatible types: String cannot be converted to Integer
		String n = list.get(0);   // fix: the generic type is already String
		System.out.println(n);    // Hello
	}

	public static void main(String[] args) {
		examples();
		preventWithInstanceof();
	}
}

/* Expected output:
class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
class [Ljava.lang.String; cannot be cast to class [Ljava.lang.Integer; ([Ljava.lang.String; and [Ljava.lang.Integer; are in module java.base of loader 'bootstrap')
obj is not an Integer
Hello
*/
