public class DiceItem extends BagItemSuperclass{
	int currBustValue;
	
	@Override
	public int ItemDrawn() {
		System.out.println("Oh no! You drew a four-sized die and need to roll it...");
		
		int roll = (int) Math.random() * 3;
		System.out.println("You rolled a" + roll + "so that will be added to your bust total!");
		this.currBustValue += roll;
		return currBustValue;
	}

}
