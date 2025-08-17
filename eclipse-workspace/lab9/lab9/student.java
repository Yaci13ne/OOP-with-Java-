package lab9;

public class student {

	private String name ;
	private int age;
	private String level;
	
	student(String name,int age,String level){
		this.name= name;
		this.age=age;
		this.level = level;
		
		
	}

	public String getName() {
		return name;
	}



	public int getAge() {
		return age;
	}



	

	public String getLevel() {
		return level;
	}


	public void DisplayDet(student s) {
		System.out.printf("%s %d %s ",s.getName(),s.getAge(),s.getLevel());
		
		
	}
	
	
	
}
