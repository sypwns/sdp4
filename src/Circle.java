// Refined Abstraction: Extends the abstraction with specific shape properties.
public class Circle extends Shape {
    private double radius;

    // Clean Code principle: Descriptive variable names (`radius`).
    public Circle(double radius, Renderer renderer) {
        super(renderer); // Calls the Abstraction constructor to establish the bridge.
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.print("Shape: Drawing Circle. ");
        // Delegate drawing responsibility to the concrete renderer implementation.
        renderer.renderCircle(radius);
    }
}