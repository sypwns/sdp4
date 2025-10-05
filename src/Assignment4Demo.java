// Client: Demonstrates the Bridge Pattern and its runtime flexibility.
public class Assignment4Demo {
    public static void main(String[] args) {
        // 1. Create the Concrete Implementors (Renderers)
        Renderer vectorRenderer = new VectorRenderer();
        Renderer rasterRenderer = new RasterRenderer();

        System.out.println("--- Scenario 1: Vector Graphics Environment ---");
        // 2. Create Shapes (Abstractions) and link them to a VectorRenderer at runtime
        Shape vectorCircle = new Circle(10.0, vectorRenderer);
        Shape vectorSquare = new Square(5.0, vectorRenderer);

        vectorCircle.draw();
        vectorSquare.draw();
        System.out.println();

        System.out.println("--- Scenario 2: Raster Graphics Environment ---");
        // 3. Reuse the Shape classes but change the implementation to RasterRenderer
        Shape rasterCircle = new Circle(15.5, rasterRenderer);
        Shape rasterSquare = new Square(8.2, rasterRenderer);

        rasterCircle.draw();
        rasterSquare.draw();
        System.out.println();

        System.out.println("--- Benefit: Changing implementation at runtime ---");
        // A single Circle object can be initialized with any Renderer.
        Shape circle = new Circle(7.0, rasterRenderer);
        circle.draw(); // Draws as Raster

        // If we could change the implementor reference in Abstraction:
        // circle.setRenderer(vectorRenderer); 
        // circle.draw(); // Would draw as Vector

        // Demonstration of extending Abstraction without modifying Implementor:
        vectorCircle.resizeByFactor(2);
    }
}