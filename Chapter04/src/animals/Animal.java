package animals;

// protected: the name is open to subclasses (also to Cat in another package);
// because health is private, it is used only in Animal's own code.
// The Animal on the "A Subtle protected Rule" slide is a subset of this class.
public class Animal {
	protected String name;  // subclasses
	private double health;  // Animal only

	public Animal(String name) {
		this.name = name;
		health = 100.0;
	}
	public double getHealth() { return health; }
	protected void heal(double amount) {
		health += amount;
	}
}
