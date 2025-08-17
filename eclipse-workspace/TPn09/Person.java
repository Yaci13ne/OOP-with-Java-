import java.util.Objects;

public class Person {
String name;
int age;

Person(String name , int age){
	this.name = name ;
	this.age = age;
}


@Override
public boolean equals(Object obj) {
	   Person person = (Person) obj;
    if (this == obj) return true;  // this refer to p1 and obj refer to p4 (p1.equals(p4)).
    if (obj == null || getClass() != obj.getClass()) return false;
 
  if( age == person.age && Objects.equals(name, person.name))
	 return true;
  else return false;}


@Override
public int hashCode() {
    return Objects.hash(name, age);
}


}

