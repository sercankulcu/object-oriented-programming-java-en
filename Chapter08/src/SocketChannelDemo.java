import java.io.*;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.channels.UnresolvedAddressException;
import java.nio.charset.StandardCharsets;

// Using a SocketChannel: an HTTP request is written from a buffer to the socket, the first line of the reply is read.
// Without a network the error is caught.
public class SocketChannelDemo {
	public static void main(String[] args) {
		try (SocketChannel socketChannel = SocketChannel.open()) {
			socketChannel.connect(new InetSocketAddress("example.com", 80));
			ByteBuffer buffer = ByteBuffer.allocate(1024);
			buffer.put(("GET / HTTP/1.1\r\nHost: example.com\r\n"
					+ "Connection: close\r\n\r\n").getBytes(StandardCharsets.US_ASCII));
			buffer.flip();
			// Write the request to the socket
			socketChannel.write(buffer);
			// Read the response
			buffer.clear();
			socketChannel.read(buffer);
			buffer.flip();
			String reply = StandardCharsets.US_ASCII.decode(buffer).toString();
			System.out.println(reply.substring(0, reply.indexOf("\r\n")));   // HTTP/1.1 200 OK
		} catch (IOException e) {
			e.printStackTrace();
		} catch (UnresolvedAddressException e) {
			System.out.println("Could not resolve the address (no network?): " + e);
		}
	}
}

/* Expected output:
HTTP/1.1 200 OK
*/
