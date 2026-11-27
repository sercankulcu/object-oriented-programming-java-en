package encapsulation;

// Contract: if the precondition is broken, addData returns false; a
// successful addition increases count by one (postcondition).
public class Contract {

	static class DataService {
		private int count = 0;

		/**
		 * Adds a record to the database.
		 * Precondition: data is not null or empty.
		 * Postcondition: returns true if added,
		 *   and count grows by 1.
		 */
		public boolean addData(String data) {
			if (data == null || data.isEmpty()) {
				return false;   // precondition broken
			}
			// ... add data to the database ...
			count++;
			return true;        // postcondition met
		}

		public int getCount() {
			return count;
		}
	}

	public static void main(String[] args) {
		// Full example
		DataService service = new DataService();
		System.out.println(service.addData("Ali"));     // true
		System.out.println(service.addData(""));        // false
		System.out.println(service.addData(null));      // false
		System.out.println(service.getCount());         // 1

		// Code tracing
		DataService service2 = new DataService();
		System.out.println(service2.addData("Ayşe"));   // true
		System.out.println(service2.addData(null));     // false
		System.out.println(service2.addData(""));       // false
		System.out.println(service2.addData("Can"));    // true
		System.out.println(service2.getCount());        // 2
	}
}

/* Expected output:
true
false
false
1
true
false
false
true
2
*/
