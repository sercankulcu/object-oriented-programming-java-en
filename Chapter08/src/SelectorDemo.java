import java.io.*;
import java.net.BindException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Set;

// A server with a Selector: a single thread watches several channels.
// In the slides the loop is infinite (while (true)); here the program connects a client to itself
// and leaves the loop once the first connection is accepted.
public class SelectorDemo {
	public static void main(String[] args) throws IOException {
		ServerSocketChannel server = ServerSocketChannel.open();
		Selector selector = Selector.open();
		try {
			server.bind(new InetSocketAddress(8080));
		} catch (BindException e) {
			server.bind(new InetSocketAddress(0));   // a free port if 8080 is taken
		}
		server.configureBlocking(false);
		server.register(selector, SelectionKey.OP_ACCEPT);

		// Test client: connects to the server
		int port = ((InetSocketAddress) server.getLocalAddress()).getPort();
		SocketChannel client = SocketChannel.open(new InetSocketAddress(InetAddress.getLoopbackAddress(), port));

		boolean done = false;
		while (!done) {                            // in the slides: while (true)
			int ready = selector.select();
			if (ready > 0) {
				Set<SelectionKey> keys = selector.selectedKeys();
				for (SelectionKey key : keys) {
					if (key.isAcceptable()) {
						// accept a connection
						SocketChannel accepted = server.accept();
						System.out.println("Connection accepted");   // Connection accepted
						accepted.close();
						done = true;
					} else if (key.isReadable()) {
						// read data
					}
				}
				keys.clear(); // drop handled keys
			}
		}
		client.close();
		selector.close();
		server.close();
	}
}

/* Expected output:
Connection accepted
*/
