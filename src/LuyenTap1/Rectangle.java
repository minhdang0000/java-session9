package LuyenTap1;
//        +-------------------------------------------+
//        |                 Rectangle                 |
//        +-------------------------------------------+
//        | - width: double                           |
//        | - height: double                          |
//        +-------------------------------------------+
//        | + Rectangle()                             |
//        | + Rectangle(width: double, height: double)|
//        | + getWidth(): double                      |
//        | + setWidth(width: double): void           |
//        | + getHeight(): double                     |
//        | + setHeight(height: double): void         |
//        | + getArea(): double                       |
//        | + getPerimeter(): double                  |
//        | + printInfo(): void                       |
//        +-------------------------------------------+
public class Rectangle {
    private double width;
    private double height;

    public Rectangle() {
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
    public double getArea() {
        return width * height;
    }
    public double getPerimeter() {
        return 2 * (width + height);
    }
    public void printInfo() {
        System.out.println("width: " + width);
        System.out.println("height: " + height);
        System.out.println("area: " + getArea());
        System.out.println("perimeter: " + getPerimeter());
    }
}
