package encapsulation;

import java.util.Date;

// Resolving a class name clash: one is imported (java.util.Date), the
// other is written with its full name (java.sql.Date).
public class DateDemo {
	public static void main(String[] args) {
		Date start = new Date(0);      // java.util
		java.sql.Date sqlDate =        // full name
				java.sql.Date.valueOf("2024-09-16");
		System.out.println(start.getTime());   // 0
		System.out.println(sqlDate);           // 2024-09-16
	}
}

/* Expected output:
0
2024-09-16
*/
