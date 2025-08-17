import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) {
Person p1 = new Person("ali",13);
Person p111 = new Person("ali",13);
Person p11 = new Person("ali",13);

Set <Person> s = new HashSet<>();
s.add(p11);
s.add(p111);
s.add(p1);


System.out.println(s);

	}

}
