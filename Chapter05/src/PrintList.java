import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

// Programming to an interface: because the parameter type is List,
// the same method works with both ArrayList and LinkedList.
public class PrintList {
	// The parameter type is an interface: works with any List
	static void print(List<String> list) {
		for (String s : list) {
			System.out.print(s + " ");
		}
		System.out.println("(" + list.size() + " items)");
	}

	public static void main(String[] args) {
		List<String> a = new ArrayList<>();
		a.add("Apple");
		a.add("Pear");
		List<String> b = new LinkedList<>(a);  // the same elements
		b.add("Cherry");
		print(a);   // Apple Pear (2 items)
		print(b);   // Apple Pear Cherry (3 items)
	}
}

/* Expected output:
Apple Pear (2 items)
Apple Pear Cherry (3 items)
*/
