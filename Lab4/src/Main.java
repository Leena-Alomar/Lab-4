import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    void main(String[] args) {

        Scanner input =new Scanner(System.in);
        System.out.println("\n ˗ˏˋ ★ ˎˊ˗ welcome !!₊˚ʚ ᗢ₊˚✧ ﾟ.");
        System.out.println("To The Area Calculator Please choose a shape:\n 1.\uD83D\uDD35 Cricle\n 2.\uD83D\uDFE5 Rectangle\n 3.\uD83D\uDD3A Triangle\n (-1 To Exit\uD83D\uDEAB)");
        int choice=input.nextInt();

        while(choice!=-1){
            if(choice ==1){
                System.out.println("----------------------------------------------------");
                System.out.println("Testing Circle \uD83D\uDD35 : \n");
                Circle circle = new Circle();
                try{
                    input.nextLine();
                    System.out.println("Please Entre The Radius of circle:");
                    String ra=input.nextLine();
                    double rad=Double.parseDouble(ra);
                    circle.setRadius(rad);
                    System.out.println("\uD83D\uDD39 The radius is : "+circle.getRadius());
                    System.out.println("\uD83D\uDD39 The area is : "+circle.calculateArea());
                    System.out.println("\uD83D\uDD39 The Circumfrence is : "+circle.calculatCircumfrence());
                    System.out.println("----------------------------------------------------");
                    System.out.println("Please choose a shape:\n 1.\uD83D\uDD35 Cricle\n 2.\uD83D\uDFE5 Rectangle\n 3.\uD83D\uDD3A Triangle\n (-1 To Exit\uD83D\uDEAB)");
                    choice=input.nextInt();
                }catch(InputMismatchException e){
                    System.out.println("Invalid input Please Entre a number Like 12.5");
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }


            }else if(choice==2){
                System.out.println("----------------------------------------------------");
                System.out.println("Testing Rectangle \uD83D\uDFE5 : \n");
                Rectangle rectangle =new Rectangle();
                try{
                    input.nextLine();
                    System.out.println("Please Entre The width of rectangle:");
                    String wi=input.nextLine();
                    double width=Double.parseDouble(wi);
                    System.out.println("Please Entre The length of rectangle:");
                    String le=input.nextLine();
                    double length=Double.parseDouble(le);
                    rectangle.setLength(length);
                    rectangle.setWidth(width);
                    System.out.println("\uD83D\uDD39 The width is : "+rectangle.getWidth());
                    System.out.println("\uD83D\uDD39 The length is : "+rectangle.getLength());
                    System.out.println("\uD83D\uDD39 The area is : "+rectangle.calculateArea());
                    System.out.println("\uD83D\uDD39 The perimeter  is : "+rectangle.calculatCircumfrence());
                    System.out.println("----------------------------------------------------");
                    System.out.println("Please choose a shape:\n 1.\uD83D\uDD35 Cricle\n 2.\uD83D\uDFE5 Rectangle\n 3.\uD83D\uDD3A Triangle\n (-1 To Exit\uD83D\uDEAB)");
                    choice=input.nextInt();
                }catch(InputMismatchException e){
                    System.out.println("Invalid input Please Entre a number Like 12.5");
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }

            }
            else if(choice ==3){
                System.out.println("----------------------------------------------------");
                System.out.println("Testing Triangle \uD83D\uDD3A : \n");
                Triangle triangle =new Triangle();
                try{
                    input.nextLine();
                    System.out.println("Please Entre The height of triangle:");
                    String he=input.nextLine();
                    double height=Double.parseDouble(he);
                    triangle.setHeight(height);
                    System.out.println("Please Entre The base of triangle:");
                    String ba=input.nextLine();
                    double base=Double.parseDouble(ba);
                    triangle.setBase(base);
                    System.out.println("\uD83D\uDD39 The height is : "+triangle.getHeight());
                    System.out.println("\uD83D\uDD39 The base is : "+triangle.getBase());
                    System.out.println("\uD83D\uDD39 The area is : "+triangle.calculateArea());
                    System.out.println("\uD83D\uDD39 The perimeter  is : "+triangle.calculatCircumfrence());
                    System.out.println("----------------------------------------------------");
                    System.out.println("Please choose a shape:\n 1.\uD83D\uDD35 Cricle\n 2.\uD83D\uDFE5 Rectangle\n 3.\uD83D\uDD3A Triangle\n (-1 To Exit\uD83D\uDEAB)");
                    choice=input.nextInt();
                }catch (InputMismatchException e){
                    System.out.println("Invalid input Please Entre a number Like 12.5");
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }

            }
            else{
                System.out.println("\uD835\uDC13\uD835\uDC11\uD835\uDC18 \uD835\uDC00\uD835\uDC06\uD835\uDC00\uD835\uDC08\uD835\uDC0D ﹕↻");
                System.out.println("Please choose a shape:\n 1.\uD83D\uDD35 Cricle\n 2.\uD83D\uDFE5 Rectangle\n 3.\uD83D\uDD3A Triangle\n (-1 To Exit\uD83D\uDEAB)");
                choice=input.nextInt();
            }

        }

    }
}
