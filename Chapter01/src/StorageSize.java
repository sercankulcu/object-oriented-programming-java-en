// How much space does it take? Size of images and sound in bytes.
// Computed with long; int could overflow.
public class StorageSize {
	public static void main(String[] args) {
		long pixels = 1920L * 1080;  // one Full HD frame
		long frame = pixels * 3;     // R, G, B: 3 bytes
		long perSecond = frame * 30; // 30 frames per second
		System.out.println("Pixels: " + pixels);                 // Pixels: 2073600
		System.out.println("Frame (bytes): " + frame);          // Frame (bytes): 6220800
		System.out.println("1 second (bytes): " + perSecond);    // 1 second (bytes): 186624000
		System.out.println("1 minute (MB): "
				+ perSecond * 60 / 1_000_000);                   // 1 minute (MB): 11197
		// 44.1 kHz, 16 bit (2 bytes), stereo, 1 minute
		long audio = 44_100L * 2 * 2 * 60;
		System.out.println("1 min CD audio (bytes): " + audio);  // 1 min CD audio (bytes): 10584000
	}
}

/* Expected output:
Pixels: 2073600
Frame (bytes): 6220800
1 second (bytes): 186624000
1 minute (MB): 11197
1 min CD audio (bytes): 10584000
*/
