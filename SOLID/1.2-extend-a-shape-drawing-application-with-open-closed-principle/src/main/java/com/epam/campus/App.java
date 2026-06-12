package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("<<Shape Drawer>>");

        Circle circle=new Circle(3);
        Rectangle rectangle =new Rectangle(4,5);
        Triangle triangle = new Triangle(5,3);

        circle.draw();
        System.out.println("Area : "+circle.getArea());
        rectangle.draw();
        System.out.println("Area : "+rectangle.getArea());
        triangle.draw();
        System.out.println("Area : "+triangle.getArea());
    }
}
