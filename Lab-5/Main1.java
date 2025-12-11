class Shape {
    double getArea() {
        return 0;
    }
}

class Circle extends Shape {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }
}

class Square extends Shape {
    int length;

    Square(int length) {
        this.length = length;
    }

    @Override
    double getArea() {
        return length * length;
    }
}

class Rectangle extends Shape {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double getArea() {
        return width * height;
    }
}

public class Main1 {
    public static void main(String[] args) {

        Circle c = new Circle(5);
        Square s = new Square(4);
        Rectangle r = new Rectangle(6, 3);

        System.out.println("Circle Area = " + c.getArea());
        System.out.println("Square Area = " + s.getArea());
        System.out.println("Rectangle Area = " + r.getArea());
    }
}
