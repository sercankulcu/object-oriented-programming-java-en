import java.io.*;
import java.net.InetSocketAddress;
import java.nio.channels.FileChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.UnresolvedAddressException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

// Creating and closing channels: a FileChannel opens onto a file, a SocketChannel onto a network connection.
// Without a network the connection error is caught and a message is printed.
public class ChannelOpenClose {
	public static void main(String[] args) throws IOException {
		// Setup: the file to be read
		Files.writeString(Paths.get("file.txt"), "NIO channel demo\n");

		// Create a FileChannel
		FileChannel fileChannel = FileChannel.open(
				Paths.get("file.txt"), StandardOpenOption.READ);
		// Create a SocketChannel
		SocketChannel socketChannel = SocketChannel.open();
		try {
			socketChannel.connect(new InetSocketAddress("example.com", 80));
			System.out.println("Connected: " + socketChannel.isConnected());   // Connected: true
		} catch (IOException | UnresolvedAddressException e) {
			System.out.println("Could not connect (no network?): " + e);
		}
		// Close the channels
		fileChannel.close();
		socketChannel.close();

		Files.delete(Paths.get("file.txt"));
	}
}

/* Expected output:
Connected: true
*/
