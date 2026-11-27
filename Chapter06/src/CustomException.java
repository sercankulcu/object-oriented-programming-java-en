// Choosing the right type: our own checked exception class.
// serialVersionUID was added because Exception is Serializable (-Xlint warning).
class CustomException extends Exception {
	private static final long serialVersionUID = 1L;

	public CustomException(String message) {
		super(message);
	}
}
