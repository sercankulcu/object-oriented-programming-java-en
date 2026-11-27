import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

// The basic methods of the Collection interface: size, contains, remove,
// containsAll, toArray, clear, isEmpty.
public class CollectionMethods {

	public static void main(String[] args) {
		Collection<String> colors = new ArrayList<>();
		colors.add("red");
		colors.add("green");
		colors.add("blue");
		System.out.println(colors.size());              // 3
		System.out.println(colors.contains("green"));   // true
		colors.remove("green");
		System.out.println(colors);                     // [red, blue]
		Collection<String> wanted = Arrays.asList("blue", "red");
		System.out.println(colors.containsAll(wanted)); // true
		Object[] arr = colors.toArray();
		System.out.println(arr.length);                 // 2
		colors.clear();
		System.out.println(colors.isEmpty());           // true
	}
}

/* Expected output:
3
true
[red, blue]
true
2
true
*/
