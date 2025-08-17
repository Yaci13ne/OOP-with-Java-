package lab9;

public class Main {
    public static void main(String[] args) {
        
        student s1 = new student("a", 19, "ab");
        student s2 = new student("b", 20, "ac");
        student s3 = new student("c", 21, "ad");

        
        student[] stArr = {s1, s2, s3};

        // Create a department
        departement cs = new departement(stArr);

        
        cs.addStudent("d", 22, "az");

     
        cs.showStudentDetails();

      
        cs.showStudentNames();
    }
}
