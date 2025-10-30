public class Triangle extends Shape{


    private double height;
    private double base;

    public Triangle(){}

    public Triangle(double height,double base){
        this.height=height;
        this.base=base;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }
    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return (height*base)/2;
    }

    @Override
    public double calculatCircumfrence() {
        return base*3;
    }
}
