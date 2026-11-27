// GUI: opens a window
// The first window: creating a JFrame, size, close behavior and visibility.
// The window is built on the event dispatch thread (EDT) with SwingUtilities.invokeLater.
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class JFrameDemo {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("Java JFrame Example");
			frame.setSize(400, 300);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setVisible(true);
		});
	}
}
