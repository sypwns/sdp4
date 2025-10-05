// Implementor: Defines the interface for the implementation classes (rendering APIs).
public interface Renderer {
    /**
     * Primitive operation for drawing a circle.
     * @param radius The size parameter of the circle.
     */
    void renderCircle(double radius);

    /**
     * Primitive operation for drawing a square.
     * @param sideLength The size parameter of the square.
     */
    void renderSquare(double sideLength);
}