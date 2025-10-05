// Concrete Implementor: Provides one specific implementation (e.g., using SVG or lines).
public class VectorRenderer implements Renderer {
    @Override
    public void renderCircle(double radius) {
        System.out.println("Renderer: Drawing Circle (Radius: " + radius + ") as lines/vectors.");
    }

    @Override
    public void renderSquare(double sideLength) {
        System.out.println("Renderer: Drawing Square (Side: " + sideLength + ") as lines/vectors.");
    }
}