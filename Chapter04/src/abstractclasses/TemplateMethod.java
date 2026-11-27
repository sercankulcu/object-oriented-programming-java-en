package abstractclasses;

// Template method: the final prepare() fixes the order of the steps,
// the step that varies (brew) is left to the subclass.
public class TemplateMethod {

	abstract static class Beverage {
		final void prepare() {
			boilWater();
			brew();
			System.out.println("Served");
		}
		void boilWater() {
			System.out.println("Water boiled");
		}
		abstract void brew();
	}

	static class Tea extends Beverage {
		void brew() {
			System.out.println("Tea brewed");
		}
	}

	public static void main(String[] args) {
		Beverage i = new Tea();
		i.prepare();
		// Water boiled
		// Tea brewed
		// Served
	}
}

/* Expected output:
Water boiled
Tea brewed
Served
*/
