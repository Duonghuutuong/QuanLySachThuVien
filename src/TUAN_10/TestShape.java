package TUAN_10;

public class TestShape {

    public static void main(String[] args) {
        // Khong the khoi tao truc tiep: Shape s = new Shape("red"); vi Shape la lop abstract
        // Su dung tinh da hinh: bien kieu Shape tham chieu den doi tuong lop con

        Shape s1 = new Rectangle("Red", 4, 5);
        System.out.println(s1.toString());
        System.out.println("Area: " + s1.getArea());

        Shape s2 = new Triangle("Blue", 4, 5);
        System.out.println(s2.toString());
        System.out.println("Area: " + s2.getArea());
    }
}//end class TestShape
