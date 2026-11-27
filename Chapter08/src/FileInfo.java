import java.io.*;

// File and folder operations with File: exists, create, properties, list, delete.
public class FileInfo {
	public static void main(String[] args) throws IOException {
		File dir = new File("sample");
		File file = new File("sample/file.txt");
		System.out.println("exists: " + file.exists());           // exists: false
		System.out.println("mkdir: " + dir.mkdir());              // mkdir: true
		System.out.println("created: " + file.createNewFile());   // created: true
		System.out.println("isFile: " + file.isFile());           // isFile: true
		System.out.println("isDir: " + file.isDirectory());       // isDir: false
		System.out.println("readable: " + file.canRead());        // readable: true
		System.out.println("writable: " + file.canWrite());       // writable: true
		System.out.println("size: " + file.length());             // size: 0
		String[] items = dir.list();
		System.out.println("in dir: " + items.length + " item(s)");   // in dir: 1 item(s)
		long time = file.lastModified();
		System.out.println("time > 0: " + (time > 0));            // time > 0: true
		System.out.println("deleted: " + file.delete());          // deleted: true
		System.out.println("exists: " + file.exists());           // exists: false
		dir.delete();
	}
}

/* Expected output:
exists: false
mkdir: true
created: true
isFile: true
isDir: false
readable: true
writable: true
size: 0
in dir: 1 item(s)
time > 0: true
deleted: true
exists: false
*/
