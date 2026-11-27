import java.io.*;

// Fixed-length records with RandomAccessFile: each grade is a 4-byte int, record i is at (i - 1) * 4.
public class Records {
	public static void main(String[] args) throws IOException {
		RandomAccessFile f = new RandomAccessFile("n.dat", "rw");
		int[] grades = {70, 85, 90, 45, 60};
		for (int n : grades)
			f.writeInt(n);              // 4 bytes each
		System.out.println("Length: " + f.length());           // Length: 20
		f.seek(2 * 4);                  // go to record 3
		System.out.println("Grade 3: " + f.readInt());         // Grade 3: 90
		System.out.println("Position: " + f.getFilePointer()); // Position: 12
		f.seek(3 * 4);                  // record 4
		f.writeInt(50);                 // 50 replaces 45
		f.seek(0);
		int total = 0;
		while (f.getFilePointer() < f.length())
			total += f.readInt();
		System.out.println("Total: " + total);                // Total: 355
		f.close();

		new File("n.dat").delete();
	}
}

/* Expected output:
Length: 20
Grade 3: 90
Position: 12
Total: 355
*/
