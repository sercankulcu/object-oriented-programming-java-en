// GUI: opens a window
// Drawing with paintComponent: rectangle, line, oval, text; using Color and Font.
// Three panels are shown side by side in one window.
import java.awt.*;
import javax.swing.*;

@SuppressWarnings("serial")  // Swing subclasses: serialization is not used
public class GraphicsDrawing {

	// Drawing with paintComponent
	static class DrawPanel extends JPanel {
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);     // clear the background
			g.setColor(Color.BLUE);
			g.drawRect(20, 30, 50, 70);  // x, y, width, height
			g.drawString("Hello, Java Graphics!", 100, 100);
		}
	}

	// Shapes: code and result
	static class ShapesPanel extends JPanel {
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.drawLine(10, 10, 110, 60);
			g.drawRect(130, 10, 80, 50);
			g.fillRect(230, 10, 80, 50);
			g.drawOval(10, 80, 100, 60);
			g.fillOval(130, 80, 60, 60);
			g.drawString("Hello", 230, 115);
		}
	}

	// The Font class
	static class FontPanel extends JPanel {
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.setColor(new Color(0, 102, 204));
			g.setFont(new Font("Serif", Font.BOLD, 24));
			g.drawString("Java", 20, 40);
			g.setFont(new Font("Monospaced", Font.PLAIN, 14));
			g.drawString("Swing", 20, 70);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JPanel body = new JPanel(new GridLayout(1, 3));
			body.add(new DrawPanel());
			body.add(new ShapesPanel());
			body.add(new FontPanel());
			JFrame window = new JFrame("Graphics Drawing");
			window.add(body);
			window.setSize(1000, 200);
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			window.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
