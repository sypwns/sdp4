// Abstraction: Defines the high-level control logic and maintains a reference to the Implementor.
public abstract class Shape {
    // The bridge: A reference to the Implementor interface (Renderer).
    protected Renderer renderer;

    // Constructor establishes the bridge via composition.
    // Clean Code principle: Dependency Injection in the constructor (loose coupling).
    protected Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    // Client-facing method, delegates the low-level work to the Implementor.
    public abstract void draw();

    // An optional high-level operation that could use multiple low-level renderer methods.
    public void resizeByFactor(double factor) {
        System.out.println(this.getClass().getSimpleName() + " is resizing...");
        // In a real scenario, this would update shape properties
        // and trigger a redraw using the renderer.
    }
}