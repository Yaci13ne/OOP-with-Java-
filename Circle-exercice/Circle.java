
public class Circle {
    private double radius;
    private String color;

    // Setter for radius
    public void setRadius(double radius) { 
        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() { 
        return this.radius; 
    }

    // Setter for color
    public void setColor(String color) {
        this.color = color;
    }

    // Getter for color
    public String getColor() {
        return this.color;
    }

    // Method to calculate area
    public double getArea() { 
        return Math.PI * (radius * radius);
    }

    // Method to calculate circumference
    public double getCircumference() { 
        return 2 * Math.PI * radius;
    }

    // Overridden toString method
    @Override
    public String toString() {
        return "Circle [radius=" + radius + ", color=" + color + "]";
    }
}
