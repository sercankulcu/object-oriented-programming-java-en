package objectsclasses;

// Method example: a send method that takes parameters and returns a boolean.
public class Email {
	public boolean send(String to, String subject,
						String body) {
		// A simulation instead of real sending
		if (to == null || !to.contains("@")) {
			return false;               // failed
		}
		System.out.println(to + " <- " + subject);
		return true;                    // succeeded
	}

	public static void main(String[] args) {
		Email e = new Email();
		boolean s1 = e.send("ali@example.com", "Homework", "Attached");   // ali@example.com <- Homework
		boolean s2 = e.send("ali.example.com", "Homework", "Attached");
		System.out.println(s1 + " " + s2);                                // true false
	}
}

/* Expected output:
ali@example.com <- Homework
true false
*/
