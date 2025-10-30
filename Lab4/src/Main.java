import java.util.Scanner;
public class Main{
    void main(String[] args) {

        Scanner input =new Scanner(System.in);

        System.out.println("----------------------------------------------------");
        System.out.println("Testing Circle: \n");
        Circle circle = new Circle();
        System.out.println("Please Entre The Radius of circle:");
        String ra=input.nextLine();
        double rad=Double.parseDouble(ra);
        circle.setRadius(rad);
        System.out.println("The radius is : "+circle.getRadius());
        System.out.println("The area is : "+circle.calculateArea());
        System.out.println("The Circumfrence is : "+circle.calculatCircumfrence());
        System.out.println("----------------------------------------------------");

        System.out.println("Testing Rectangle: \n");
        Rectangle rectangle =new Rectangle();
        System.out.println("Please Entre The width of rectangle:");
        String wi=input.nextLine();
        double width=Double.parseDouble(wi);
        System.out.println("Please Entre The length of rectangle:");
        String le=input.nextLine();
        double length=Double.parseDouble(le);
        rectangle.setLength(length);
        rectangle.setWidth(width);
        System.out.println("The width is : "+rectangle.getWidth());
        System.out.println("The length is : "+rectangle.getLength());
        System.out.println("The area is : "+rectangle.calculateArea());
        System.out.println("The perimeter  is : "+rectangle.calculatCircumfrence());
        System.out.println("----------------------------------------------------");


        System.out.println("Testing Triangle: \n");
        Triangle triangle =new Triangle();
        System.out.println("Please Entre The height of triangle:");
        String he=input.nextLine();
        double height=Double.parseDouble(he);
        triangle.setHeight(height);
        System.out.println("Please Entre The base of triangle:");
        String ba=input.nextLine();
        double base=Double.parseDouble(ba);
        triangle.setBase(base);
        System.out.println("The height is : "+rectangle.getWidth());
        System.out.println("The base is : "+rectangle.getLength());
        System.out.println("The area is : "+rectangle.calculateArea());
        System.out.println("The perimeter  is : "+rectangle.calculatCircumfrence());
        System.out.println("----------------------------------------------------");


    }
}
