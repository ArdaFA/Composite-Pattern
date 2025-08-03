// Leaf
// Another basic building block of the composition.
public class Circle implements Shape {

    // @Override
    public void draw(String fillColor) {
        System.out.println("Drawing a Circle with color " + fillColor);
    }
}
