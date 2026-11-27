package encapsulation;

// Information hiding: Main only calls addData; the connection object
// and the connect/add/close steps are hidden inside DataService.
public class InformationHiding {

	// A simple simulation that prints to the screen; Main would not change even with a real driver.
	static class DbConnection {
		void connect() {
			System.out.println("Connection opened");
		}
		void addData(String data) {
			System.out.println("Added: " + data);
		}
		void close() {
			System.out.println("Connection closed");
		}
	}

	static class DataService {
		private DbConnection conn;
		// usable without knowing the internals of the method.
		public void addData(String data) {
			conn = new DbConnection();
			conn.connect();
			conn.addData(data);
			conn.close();
		}
	}

	static class Main {
		public static void main(String[] args) {
			DataService service = new DataService();
			service.addData("Ayşe");
			// Connection opened
			// Added: Ayşe
			// Connection closed
		}
	}

	public static void main(String[] args) {
		Main.main(args);
	}
}

/* Expected output:
Connection opened
Added: Ayşe
Connection closed
*/
