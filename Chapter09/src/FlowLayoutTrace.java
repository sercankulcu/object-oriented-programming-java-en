import java.awt.*;
import javax.swing.*;

// FlowLayout: buttons are placed in a row as far as they fit, the row is centered,
// and what does not fit moves to the next row.
// No window is opened; doLayout() computes the positions.
public class FlowLayoutTrace {
	public static void main(String[] args) {
		int[] w = {90, 60, 110, 70, 80};
		JPanel panel = new JPanel();   // FlowLayout(CENTER, 5, 5)
		panel.setSize(260, 120);
		for (int i = 0; i < w.length; i++) {
			JButton b = new JButton("B" + i);
			b.setPreferredSize(new Dimension(w[i], 30));
			panel.add(b);
		}
		panel.doLayout();              // compute the positions
		for (Component c : panel.getComponents())
			System.out.println(c.getX() + ", " + c.getY());
		// 52, 5
		// 147, 5
		// 37, 40
		// 152, 40
		// 90, 75
	}
}

/* Expected output:
52, 5
147, 5
37, 40
152, 40
90, 75
*/
