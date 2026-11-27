import java.awt.*;
import javax.swing.*;

// BorderLayout: five regions (north, south, west, east, center) and gaps.
// No window is opened; the region of each button is printed.
public class BorderLayoutExample {
	public static void main(String[] args) {
		JPanel panel = new JPanel();
		BorderLayout layout = new BorderLayout();
		layout.setHgap(5);
		layout.setVgap(5);
		panel.setLayout(layout);
		panel.add(new JButton("North"), BorderLayout.NORTH);
		panel.add(new JButton("South"), BorderLayout.SOUTH);
		panel.add(new JButton("West"), BorderLayout.WEST);
		panel.add(new JButton("East"), BorderLayout.EAST);
		panel.add(new JButton("Center"), BorderLayout.CENTER);

		for (Component c : panel.getComponents())
			System.out.println(((JButton) c).getText() + " -> " + layout.getConstraints(c));
		// North -> North
		// South -> South
		// West -> West
		// East -> East
		// Center -> Center
		System.out.println(layout.getHgap() + " " + layout.getVgap());  // 5 5
	}
}

/* Expected output:
North -> North
South -> South
West -> West
East -> East
Center -> Center
5 5
*/
