// Refined Abstraction: Another concrete extension of the abstraction.
public class Square extends Shape {
    private double sideLength;

    public Square(double sideLength, Renderer renderer) {
        super(renderer);
        this.sideLength = sideLength;
    }

    @Override
    public void draw() {
        System.out.print("Shape: Drawing Square. ");
        // Delegate drawing responsibility to the concrete renderer implementation.
        renderer.renderSquare(sideLength);
    }
}