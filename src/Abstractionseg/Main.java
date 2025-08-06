package Abstractionseg;

public class Main {
    public static void main(String[] args) {
        Shape s1 = new Circle();
        s1.draw();        // Output: Drawing a Circle
        s1.display();     // Output: This is a shape

        Shape s2 = new Rectangle();
        s2.draw();        // Output: Drawing a Rectangle
        s2.display();     // Output: This is a shape
    }
}


//Abstraction is the process of hiding the implementation details
// and showing only the essential features of an object.