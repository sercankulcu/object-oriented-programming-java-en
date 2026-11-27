import java.io.*;
import java.net.URI;
import java.net.URL;

// Downloading a web page: URL.openStream gives an InputStream that is copied to a file byte by byte.
// Without a network the error is caught and a message is printed. The size depends on the page.
public class WebDownload {
	static void download() throws IOException {
		URL url = URI.create("https://sercankulcu.github.io/").toURL();
		BufferedInputStream bis = new BufferedInputStream(url.openStream());
		FileOutputStream fos = new FileOutputStream(new File("copy.html"));
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		for (int c = bis.read(); c != -1; c = bis.read()) {
			bos.write(c);
		}
		bis.close();
		bos.close();
		System.out.println("copy.html: " + new File("copy.html").length() + " bytes");   // example: copy.html: 14283 bytes
	}

	public static void main(String[] args) {
		try {
			download();
		} catch (IOException e) {
			System.out.println("Could not download (no network?): " + e);
		} finally {
			new File("copy.html").delete();
		}
	}
}

/* Note: the output of this program varies on every run (the current size of the page and the network
   connection); the block below is one sample run. Without a network, or if the certificate cannot be
   verified, the program prints "Could not download (no network?): ...". */
/* Expected output:
copy.html: 14283 bytes
*/
