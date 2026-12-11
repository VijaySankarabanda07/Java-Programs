package constructor;

public class Constructor {
	String playerName;
	static int level;
	int kills ;
	double kdRatio;
	long diamonds ;
	Constructor(String playerName, int level, int kills,double kdRatio) {
		this.playerName = playerName;
		this.level = level;
		this.kills = kills;
		this.kdRatio=kdRatio;
		
	}

	Constructor(String playerName, int level, int kills) {
		System.out.println("-------------------------------------------------");
		
		this.playerName = playerName;
		this.level = level;
		this.kills = kills;
		
		System.out.println("two-arg constructor");
		System.out.println("-------------------------------------------------");
		
	}

	//Constructor(String playerName, int level) {
//		this.playerName = playerName;
//		this.level = level;
//		System.out.println("one-arg constructor");
//	//}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("FREE FIRE GAME DETAILS");
		
		System.out.println("-------------------------------------------------");
	
		Constructor c = new Constructor("Vijay_OP", 65, level);
		Constructor c4= new Constructor("Gopi_OP", 65,2500,1000.0);
		

		
		c.freefire();
		c4.freefire();
		
	
	}

	void freefire() {
		System.out.println("playername:" + playerName);

		System.out.println("player level=" + level);
		
		System.out.println("player kills="+kills);
		

	}

}
