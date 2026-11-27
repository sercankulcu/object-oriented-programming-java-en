// GUI: opens a window
// Simple drawing program: pressing the mouse starts a new curve, dragging adds points,
// paintComponent draws every curve by joining consecutive points.
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

@SuppressWarnings({"serial", "this-escape"})  // Swing subclass: serialization is not used
public class SimpleDrawPanel extends JPanel {
	private List<List<Point>> curves = new ArrayList<>();

	public SimpleDrawPanel() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				var curve = new ArrayList<Point>();
				curve.add(new Point(e.getX(), e.getY()));
				curves.add(curve);
			}
		});
		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				curves.get(curves.size() - 1)
						.add(new Point(e.getX(), e.getY()));
				repaint(0, 0, getWidth(), getHeight());
			}
		});
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		for (var curve : curves) {
			var previous = curve.get(0);
			for (var point : curve) {
				g.drawLine(previous.x, previous.y, point.x, point.y);
				previous = point;
			}
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			var frame = new JFrame("Simple Drawing Program");
			frame.getContentPane().add(new SimpleDrawPanel(),
					BorderLayout.CENTER);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setSize(400, 300);
			frame.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
