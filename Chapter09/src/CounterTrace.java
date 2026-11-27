import javax.swing.*;

// Traces CounterPanel without opening a window: doClick() simulates a click on the button,
// and on every click the listener increments the counter and updates the label.
public class CounterTrace {
	public static void main(String[] args) throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			var panel = new ButtonExample.CounterPanel();
			JButton button = (JButton) panel.getComponent(0);
			JLabel label = (JLabel) panel.getComponent(1);
			System.out.println(button.getActionListeners().length);  // 1  (number of listeners)
			System.out.println(panel.getComponentCount());           // 2  (number of components)
			System.out.println(label.getText());                     // Not clicked yet
			button.doClick();
			System.out.println(label.getText());                     // 1 click(s)
			button.doClick();
			System.out.println(label.getText());                     // 2 click(s)
		});
	}
}

/* Expected output:
1
2
Not clicked yet
1 click(s)
2 click(s)
*/
