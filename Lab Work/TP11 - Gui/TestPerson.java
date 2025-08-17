import java.util.HashSet;
import java.util.Iterator;

public class TestPerson {
    public static void main(String[] args) {
    	
    	Person p1 = new Person("Alice", 25);
    	Person p2 = new Person("Alice", 25);
    	Person p3 = new Person("Alice", 25);

        HashSet<Person> people = new HashSet<>();
        people.add(p1);
        people.add(p2);
        people.add(p3);
        Iterator<Person> iterator = people.iterator();

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
        
        
        
        System.out.println("Taille du HashSet : " + people.size());
        

    }
}
