package lab9;

public class departement {
 private student[] st;
static int DepSize;


public departement(student[] st) {
	this.st = st;
	DepSize = st.length;
	
}
public void showStudentDetails() {
	System.out.println("DISPLAY DITAILS ");
	for(int i = 0 ; i<DepSize;i++)
	{
System.out.printf("student n:%d name : %s age : %d , level : %s\n",i+1,st[i].getName(),st[i].getAge(),st[i].getLevel());
}	
}

public void addStudent(String name,int age,String level)
{
	
	student[] newSt =  new student[DepSize + 1];
	
	for (int i = 0; i < DepSize; i++) {
        newSt[i] = st[i];
    }
	  newSt[DepSize] = new student(name, age, level);
	  
	  
	st=newSt;
	
	
	
	DepSize++;
}








public void showStudentNames() {
    System.out.println("Student Names:");
    for (int i = 0; i < DepSize; i++) {
        System.out.printf("Student #%d: Name: %s\n", i + 1, st[i].getName());
    }
}}



/*public void addStudent(student s)
{ 
	Scanner scanner = new Scanner(System.in);

System.out.println("Enter name ");
	String name = scanner.nextLine();

System.out.println("Enter age ");
	int age = scanner.nextInt();

System.out.println("Enter level ");
	String level = scanner.nextLine();

s = new student(name,age,level);

*/


