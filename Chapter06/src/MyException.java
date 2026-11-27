// A custom exception class: derived from Exception, passes the message to super.
public class MyException extends Exception {
	private static final long serialVersionUID = 1L;   // added for the -Xlint serial warning

	// Constructor
	public MyException(String message) {
		super(message);
	}
}
