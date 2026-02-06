class Shape {
    public double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double getRadius() {
        return radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

public class B6 {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(3, 4);
        shapes[2] = new Rectangle(6);

        double totalArea = 0;

        System.out.println("Kết quả tính toán hình học:\n");

        for (int i = 0; i < shapes.length; i++) {
            Shape s = shapes[i];
            double area = s.calculateArea();
            totalArea += area;

            if (s instanceof Circle) {
                Circle c = (Circle) s;
                System.out.println(
                        (i + 1) + ". Hình tròn (r=" + c.getRadius() + ") - Diện tích: "
                                + String.format("%.2f", area)
                );
            } else if (s instanceof Rectangle) {
                Rectangle r = (Rectangle) s;
                if (r.getWidth() == r.getHeight()) {
                    System.out.println(
                            (i + 1) + ". Hình vuông (cạnh " + r.getWidth() + ") - Diện tích: "
                                    + String.format("%.2f", area)
                    );
                } else {
                    System.out.println(
                            (i + 1) + ". Hình chữ nhật (" + r.getWidth() + " x " + r.getHeight() + ") - Diện tích: "
                                    + String.format("%.2f", area)
                    );
                }
            }

            System.out.println();
        }

        System.out.println("=> Tổng diện tích các hình: " + String.format("%.2f", totalArea));
    }
}
