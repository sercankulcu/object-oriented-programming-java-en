package encapsulation;

import java.util.*;
import java.sql.*;

// Class name clash: java.util and java.sql both contain Date; with two
// wildcard imports the short name is ambiguous, so the full name is used.
public class Ambiguous {
	public static void main(String[] args) {
		// Date date = null;
		// Ambiguous.java:6: error: reference to Date is ambiguous
		//   both class java.sql.Date in java.sql and
		//   class java.util.Date in java.util match
		java.util.Date date = null;   // fix: full name
		System.out.println(date);     // null
		List<String> list = new ArrayList<>();   // java.util.* can still be used
		System.out.println(list.size() + " " + Types.INTEGER);   // 0 4 (java.sql.Types)
	}
}

/* Expected output:
null
0 4
*/
