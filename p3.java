public class Rectangle {

    int length = 10;
    int Breadth = 5;

    public void findArea() {
        int area = length * Breadth;
        System.out.println("Length = " + length);
        System.out.println("Breadth = " + Breadth);
        System.out.println("Area = " + area);
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.findArea();
    }
}
