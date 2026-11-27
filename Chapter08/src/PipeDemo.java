import java.io.*;

// Pipe: one thread writes to a PipedOutputStream, another reads from a PipedInputStream.
public class PipeDemo {
	public static void main(String[] args) throws IOException, InterruptedException {
		PipedInputStream pis = new PipedInputStream();
		PipedOutputStream pos = new PipedOutputStream(pis);

		// Reader thread
		Thread reader = new Thread(() -> {
			try {
				int b;
				while ((b = pis.read()) != -1)
					System.out.print((char) b);
				System.out.println();
				pis.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});

		// Writer thread
		Thread writer = new Thread(() -> {
			try {
				pos.write("Hello, pipe!".getBytes());
				pos.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
		reader.start();
		writer.start();
		writer.join();
		reader.join();
		// Hello, pipe!
	}
}

/* Expected output:
Hello, pipe!
*/
