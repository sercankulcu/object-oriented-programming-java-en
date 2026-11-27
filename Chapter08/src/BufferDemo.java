import java.nio.ByteBuffer;

// ByteBuffer: written with put, switched to read mode with flip, read with get.
public class BufferDemo {
	public static void main(String[] args) {
		// Create a 1 KB ByteBuffer
		ByteBuffer buffer = ByteBuffer.allocate(1024);
		// Write data
		buffer.put("Hello from NIO".getBytes());
		System.out.println("after put  : " + buffer);   // after put  : java.nio.HeapByteBuffer[pos=14 lim=1024 cap=1024]
		// Switch the buffer to read mode
		buffer.flip();
		System.out.println("after flip : " + buffer);   // after flip : java.nio.HeapByteBuffer[pos=0 lim=14 cap=1024]
		// Read the data
		while (buffer.hasRemaining()) {
			System.out.print((char) buffer.get());
		}
		System.out.println();                             // Hello from NIO
	}
}

/* Expected output:
after put  : java.nio.HeapByteBuffer[pos=14 lim=1024 cap=1024]
after flip : java.nio.HeapByteBuffer[pos=0 lim=14 cap=1024]
Hello from NIO
*/
