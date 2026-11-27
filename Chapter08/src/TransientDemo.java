import java.io.*;

// A transient field is not serialized (it is null when read back); a static field belongs to the class and is not written to the file.
class Account implements Serializable {
	private static final long serialVersionUID = 1L;
	static int count;
	private String name;
	private transient String password;   // not written

	Account(String name, String password) {
		this.name = name;
		this.password = password;
	}

	public String toString() {
		return "Account [name=" + name + ", password=" + password + "]";
	}
}

public class TransientDemo {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Account k = new Account("ayse", "secret12");
		Account.count = 5;
		ObjectOutputStream c = new ObjectOutputStream(
				new FileOutputStream("k.ser"));
		c.writeObject(k);
		c.close();
		Account.count = 99;        // static: per class
		ObjectInputStream g = new ObjectInputStream(
				new FileInputStream("k.ser"));
		Account copy = (Account) g.readObject();
		g.close();
		System.out.println(copy);                                  // Account [name=ayse, password=null]
		System.out.println("count = " + Account.count);            // count = 99
		System.out.println("same object? " + (copy == k));         // same object? false

		new File("k.ser").delete();
	}
}

/* Expected output:
Account [name=ayse, password=null]
count = 99
same object? false
*/
