package encapsulation;

// Pre- and postconditions: the method comment states what the caller
// must provide (precondition) and what the method guarantees (postcondition).
public class PreAndPostconditions {

	static class Precondition {
		static class DataService {
			// Precondition: data != null
			public void addData(String data) {
				// check whether data is null
				// ...
			}
		}
	}

	static class Postcondition {
		static class DataService {
			// Postcondition: returns true if data was added
			public boolean addData(String data) {
				// check whether the data was added
				// ...
				return true;
			}
		}
	}

	public static void main(String[] args) {
		new Precondition.DataService().addData("Ali");      // no output
		System.out.println(new Postcondition.DataService().addData("Ali"));  // true
	}
}

/* Expected output:
true
*/
