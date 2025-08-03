// Client

// client that uses the composite pattern.
// the client can treat both individual objects (Leaf) and
// compositions of objects (Composite) uniformly through the Shape interface.
public class TestCompositePattern {

    public static void main(String[] args) {

        // Create individual leaf objects
        Shape tri1 = new Triangle();
        Shape tri2 = new Triangle();
        Shape circ1 = new Circle();

        // Create a composite object (a drawing)
        Drawing drawing = new Drawing();

        // Add the leaf objects to the composite object
        drawing.add(tri1);
        drawing.add(circ1);

        System.out.println("Client: Calling draw() on a composite object (drawing):");
        // The client calls draw() on the composite object.
        // The composite object internally calls draw() on its children.
        drawing.draw("Red");

        System.out.println("\n======================================================\n");

        // We can create a more complex structure by adding another composite
        // object into our main drawing.
        Drawing subDrawing = new Drawing();
        subDrawing.add(tri2);
        subDrawing.add(new Circle());

        // Add the smaller drawing into the main drawing
        drawing.add(subDrawing);

        System.out.println("Client: Calling draw() on the main drawing after adding a sub-drawing:");
        // Now, drawing the main object will recursively draw all its components,
        // including the sub-drawing.
        drawing.draw("Green");

        // The client doesn't need to know if it's dealing with a simple shape
        // or a complex drawing. It just calls draw().
    }
}
