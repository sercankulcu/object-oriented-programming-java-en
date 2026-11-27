import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

// Writing with a FileChannel: the bytes wrapped by ByteBuffer.wrap are written to the channel.
// "Written via channel" plus a newline is plain ASCII: 20 bytes.
public class ChannelWrite {
	public static void main(String[] args) throws IOException {
		try (FileChannel ch = FileChannel.open(Paths.get("out.txt"),
				StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {
			byte[] data = "Written via channel\n".getBytes(StandardCharsets.UTF_8);
			ByteBuffer buf = ByteBuffer.wrap(data);
			int written = ch.write(buf);
			System.out.println(written + " bytes written");   // 20 bytes written
		}

		Files.delete(Paths.get("out.txt"));
	}
}

/* Expected output:
20 bytes written
*/
