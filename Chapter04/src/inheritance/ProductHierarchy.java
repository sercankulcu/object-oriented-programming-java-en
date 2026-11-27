package inheritance;

// Example: product hierarchy. Food overrides the VAT rate, SaleProduct overrides
// the sale price and toString; the cart is printed in a single loop.
public class ProductHierarchy {

	static class Product {
		private String name;
		private double price;
		Product(String name, double price) {
			this.name = name; this.price = price;
		}
		double taxRate() { return 0.20; }
		double salePrice() { return price * (1 + taxRate()); }
		@Override public String toString() {
			double f = Math.round(salePrice() * 100) / 100.0;
			return name + ": " + f + " TL";
		}
	}

	static class Food extends Product {
		Food(String name, double price) { super(name, price); }
		@Override double taxRate() { return 0.01; }
	}

	static class SaleProduct extends Product {
		private double discount;
		SaleProduct(String name, double price, double discount) {
			super(name, price);
			this.discount = discount;
		}
		@Override double salePrice() {
			return super.salePrice() * (1 - discount);
		}
		@Override public String toString() {
			return super.toString()
				+ " (" + (int) (discount * 100) + "% off)";
		}
	}

	public static void main(String[] args) {
		Product[] cart = {new Product("Pen", 50),
			new Food("Bread", 10),
			new SaleProduct("Headphones", 1000, 0.25)};
		for (Product u : cart) System.out.println(u);
		// Pen: 60.0 TL
		// Bread: 10.1 TL
		// Headphones: 900.0 TL (25% off)
	}
}

/* Expected output:
Pen: 60.0 TL
Bread: 10.1 TL
Headphones: 900.0 TL (25% off)
*/
