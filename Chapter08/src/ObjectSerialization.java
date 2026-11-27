import java.io.*;

// Serialization: a Serializable object is written to a file with ObjectOutputStream
// and read back with ObjectInputStream.
class Student implements Serializable {
	private static final long serialVersionUID = 1L;
	private String name;
	private int age;

	public Student(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}
}

public class ObjectSerialization {
	public static void main(String[] args) {
		// Serialize
		try (ObjectOutputStream out = new ObjectOutputStream(
				new FileOutputStream("student.ser"))) {
			Student student = new Student("Ahmet", 20);
			out.writeObject(student);
			System.out.println("Serialization succeeded.");   // Serialization succeeded.
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("student.ser: " + new File("student.ser").length() + " bytes");   // student.ser: 74 bytes
		// Deserialize
		try (ObjectInputStream in = new ObjectInputStream(
				new FileInputStream("student.ser"))) {
			Student student = (Student) in.readObject();
			System.out.println("Student: " + student);      // Student: Student [name=Ahmet, age=20]
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		new File("student.ser").delete();
	}
}

/* Expected output:
Serialization succeeded.
student.ser: 74 bytes
Student: Student [name=Ahmet, age=20]
*/
