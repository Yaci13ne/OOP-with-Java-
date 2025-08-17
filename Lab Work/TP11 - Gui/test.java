import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class test{
    public static void main(String[] args) {

        Set<String> names = new HashSet<>();

        names.add("Kevin");
        names.add("Tyler");
        names.add("Mike");
        names.add("Saul");
        
        Iterator<String> iterator = names.iterator();

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }

        List<Integer> numList = new ArrayList<>();
        numList.add(1);
        numList.add(2);
        numList.add(3);
        numList.add(3);
        numList.add(2);
        System.out.println(numList);

        Set<Integer> intSet = new HashSet<>();
        intSet.addAll(numList);
        System.out.println(intSet);

    }
}