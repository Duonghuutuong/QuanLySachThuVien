package TUAN_10;

public class Rectangle extends Shape {
    private int length;
    private int width;

    public int getLength() {
        return length;
    }
    public void setLength(int length) {
        this.length = length;
    }
    public int getWidth() {
        return width;
    }
    public void setWidth(int width) {
        this.width = width;
    }

    public Rectangle() {
        super();
    }

    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return this.length * this.width;
    }

    @Override
    public String toString() {
        return "Rectangle[length=" + this.length + ", width=" + this.width + ", " + super.toString() + "]";
    }
}//end class Rectangle