
public class Retrait {
	private StringBuffer sbRetrait=new StringBuffer();
	
	public void augmenterRetrait() {
		sbRetrait.append("____");
	}
	public void diminuerRetrait() {
		sbRetrait.setLength(5);
	}
	
}
