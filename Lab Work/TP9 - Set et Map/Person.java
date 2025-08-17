import java.util.Objects;

public class Person {
	
	String name;
	int age;
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	@Override
	public boolean equals(Object p) {
		if(this== p) return true;
		if(p.getClass()!= this.getClass()) return false;
		
		
		
		Person p2 = (Person)p;
		if(this.name==  p2.name&& this.age == p2.age)
		return true;
		else return false;
	}

	
	public int hashCode() {
		
		return Objects.hash(name,age);
	}
	
	
}
