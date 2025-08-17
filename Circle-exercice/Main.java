
public class Main {
    public static void main(String[] args) {
        Circle C1 = new Circle(); 
        Circle C2 = new Circle();

        // Set radius and color for C1
        C1.setColor("red");
        C1.setRadius(8);

        // Display area and string representation of C1
        System.out.println("Area of C1: " + C1.getArea());
        System.out.println("C1: " + C1.toString());

        // Set radius and color for C2
        C2.setRadius(3.0);
        C2.setColor("blue");  // Setting color to differentiate C2

        // Display string representation of C2
        System.out.println("C2: " + C2.toString());
    }
}
