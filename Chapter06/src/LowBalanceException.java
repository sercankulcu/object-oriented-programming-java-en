// Custom exception for the bank example: carries the missing amount along with the message.
class LowBalanceException extends Exception {
	private static final long serialVersionUID = 1L;   // added for the -Xlint serial warning
	private double deficit;

	public LowBalanceException(String msg, double deficit) {
		super(msg);            // the message is kept in Throwable
		this.deficit = deficit;
	}

	public double getDeficit() {
		return deficit;
	}
}
