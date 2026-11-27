import java.awt.Color;

// java.awt.Color: creating a color from RGB, reading a component, darker().
public class ColorExample {
	public static void main(String[] args) {
		Color orange = new Color(255, 128, 0);
		System.out.println(orange);               // java.awt.Color[r=255,g=128,b=0]
		System.out.println(orange.getGreen());    // 128
		System.out.println(Color.RED.darker());   // java.awt.Color[r=178,g=0,b=0]
	}
}

/* Expected output:
java.awt.Color[r=255,g=128,b=0]
128
java.awt.Color[r=178,g=0,b=0]
*/
