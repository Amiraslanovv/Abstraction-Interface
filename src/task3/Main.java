package task3;

public class Main {

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(4),
                new Square(6.3),
                new Rectangle(12.5, 4.5)
        };
        for (Shape shape : shapes) {
            System.out.println("Perimeter of " + shape.getClass().getSimpleName()
                    + " is " + shape.calculatePerimeter());
            System.out.println("Area of " + shape.getClass().getSimpleName() + " is " + shape.calculateArea());
        }
    }
}
