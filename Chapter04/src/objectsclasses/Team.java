package objectsclasses;

// Passing the object with this: Team sends itself (this) as a
// parameter to a method of Player.
public class Team {
	private String name;
	public Team(String name) {
		this.name = name;
	}
	public void addPlayer(Player player) {
		player.joinTeam(this);   // this object
	}
	public String getName() {
		return name;
	}
	public static void main(String[] args) {
		Team team = new Team("Giresunspor");
		Player player = new Player("Mert");
		team.addPlayer(player);   // Mert -> Giresunspor
	}

	static class Player {
		private String name;
		Player(String name) {
			this.name = name;
		}
		void joinTeam(Team team) {
			String t = team.getName();
			System.out.println(name + " -> " + t);
		}
	}
}

/* Expected output:
Mert -> Giresunspor
*/
