// Temperature Conversion: Single Value. Converts a Celsius value to Fahrenheit and Kelvin.
public class Program {
	public static void main(String[] args) {
		double celsius = 25.0;
		double fahrenheit = (celsius * 1.8) + 32;
		double kelvin = celsius + 273.15;
		System.out.println(celsius + " °C = " + fahrenheit + " °F = " + kelvin + " K");
		// 25.0 °C = 77.0 °F = 298.15 K
	}
}

/* Expected output:
25.0 °C = 77.0 °F = 298.15 K
*/
