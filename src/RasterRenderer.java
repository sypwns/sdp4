// Concrete Implementor: Provides a different specific implementation (e.g., using pixels/bitmaps).
public class RasterRenderer implements Renderer {
    @Override
    public void renderCircle(double radius) {
        System.out.println("Renderer: Drawing Circle (Radius: " + radius + ") as pixels/bitmap.");
    }

    @Override
    public void renderSquare(double sideLength) {
        System.out.println("Renderer: Drawing Square (Side: " + sideLength + ") as pixels/bitmap.");
    }
}