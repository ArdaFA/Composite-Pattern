import java.util.ArrayList;
import java.util.List;

// COMPOSISTE ITSELF !!!!
// This class represents a complex component that MAY have children.
// It also implements the base Component interface.
// Its key role is to manage its children and delegate operations to them.

public class Drawing implements Shape {

    // first we need to store its child components (may have more than one)
    // this can be a leaf or another composite object
    private List<Shape> shapes = new ArrayList<>();

    // the draw method for a Composite object iterates through all its children that it may have
    // and calls their respective draw methods.
    // this is the core idea of the pattern
    // @Override
    public void draw(String fillColor) {
     System.out.println("--- Drawing a Composite Shape ---");

     for (Shape sh : shapes) {
         sh.draw(fillColor);
     }
     System.out.println("--- Composite Shape Drawn ---");
  }

    public void add(Shape s) {
        this.shapes.add(s);
    }

    public void remove(Shape s) {
        this.shapes.remove(s);
    }

    public void clear() {
        System.out.println("Clearing all the shapes from the drawing.");
        this.shapes.clear();
    }

}
