package exo02;

public class bank {
	private int money;

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	
	public void deposite(int m)
	{
		if(m<0) { System.out.println("Cant deposite "+money+"da");
		return;}
		
		this.money +=m;
		System.out.println("Amount : "+money+"da");
		
	}

	
	
}
