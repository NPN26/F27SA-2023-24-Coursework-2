public class BlankItem extends BagItemSuperclass {
	int currBustValue;
	BlankItem(){
		
	}
	@Override
	public int ItemDrawn() {
		System.out.println("Phew! You drew a blank token! Nothing happens...");
		return currBustValue;
	}

}
