import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

// Reading with a FileChannel: the channel reads data into a ByteBuffer; after flip it is read from the buffer.
public class ChannelRead {
	public static void main(String[] args) throws IOException {
		// Setup: a 17-byte file
		Files.writeString(Paths.get("file.txt"), "NIO channel demo\n");

		try (FileChannel channel = FileChannel.open(
				Paths.get("file.txt"), StandardOpenOption.READ)) {
			ByteBuffer buffer = ByteBuffer.allocate(1024);
			// Read data from the file
			int bytesRead = channel.read(buffer);
			System.out.println(bytesRead + " bytes read");   // 17 bytes read
			// Switch the buffer to read mode
			buffer.flip();
			// Print the data
			while (buffer.hasRemaining()) {
				System.out.print((char) buffer.get());          // NIO channel demo
			}
		}

		Files.delete(Paths.get("file.txt"));
	}
}

/* Expected output:
17 bytes read
NIO channel demo
*/
