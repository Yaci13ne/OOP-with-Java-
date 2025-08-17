class TestI {
int i;
public TestI(int i) {this.i = i;}
public void getI() {System.out.println ("i = " + i);
System.out.printf("%s\n",i);}
public void incrementeI(int i) {this.i += i; // this est le référent de l'objet lui-même}
}}
public class Exemple {
static TestI unTest = new TestI(5);
static void Test(TestI unTest) {
unTest = new TestI(6); 
System.out.printf("%s",unTest);System.out.printf("1 %s\n",unTest);
unTest.incrementeI(5); System.out.printf("2 %s\n",unTest);
}
public static void main(String[] args) {
Test(unTest);
System.out.printf("0 %s\n",unTest);
unTest.getI();
}
}