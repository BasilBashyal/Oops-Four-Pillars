package Abstractionseg;

abstract class Shape {
    // Abstract method (no body)
    abstract void draw();

    // Non-abstract method (has body)
    void display() {
        System.out.println("This is a shape");
    }
}