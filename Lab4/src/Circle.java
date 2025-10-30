public  class Circle extends Shape {

    private double radius;

    public Circle(){

    }
    public Circle(double radius){
        this.radius=radius;
    }


    public double getRadius(){
        return radius;
    }

    public  void setRadius(double radius){
        this.radius=radius;
    };

    public double calculateArea(){
        return radius*radius*3.14;
    };

    public double calculatCircumfrence(){
        return 2*radius*3.14;
    };
}
