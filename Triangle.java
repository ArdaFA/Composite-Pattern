// Leaf 
// This is a basic building block of the composition.
// It implements the base interface.
// A leaf object cannot have any children.

public class Triangle implements Shape {
  
    //@override
    public void draw(String fillColor) {
        System.out.println("Drawing a Triangle with color " + fillColor);
    }
}
