// GUI: opens a window
// No-entry sign: the center and radius are computed from the panel size and
// a white ring, a red disk and a white bar are drawn.
import java.awt.*;
import javax.swing.*;

@SuppressWarnings("serial")  // Swing subclass: serialization is not used
public class NoEntrySign extends JPanel {
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		var c = new Point(getWidth() / 2, getHeight() / 2); // center
		var r = Math.min(getWidth() / 2, getHeight() / 2) - 5; // radius
		var r2 = (int) (r * 0.9);   // inner radius
		var bw = (int) (r2 * 1.4);  // bar width
		var bh = (int) (r2 * 0.35); // bar height
		g.setColor(Color.WHITE);
		g.fillOval(c.x - r, c.y - r, 2 * r, 2 * r);
		g.setColor(Color.RED);
		g.fillOval(c.x - r2, c.y - r2, r2 * 2, r2 * 2);
		g.setColor(Color.WHITE);
		g.fillRect(c.x - bw / 2, c.y - bh / 2, bw, bh);
		// in a 400 x 300 window the panel is 384 x 261: c = (192, 130), r = 125, r2 = 112, bw = 156, bh = 39
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			var panel = new NoEntrySign();
			panel.setBackground(Color.GREEN.darker());
			var frame = new JFrame("A simple graphics program");
			frame.setSize(400, 300);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.getContentPane().add(panel, BorderLayout.CENTER);
			frame.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
