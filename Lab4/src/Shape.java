public abstract class Shape {
    private String color;
    private boolean filled;

    public Shape(){

    }

    public Shape(String color,boolean filled){
        this.color=color;
        this.filled=filled;
    }

    public String getColor(){
        return color;
    }
    public boolean isFilled(){

        return filled;
    }

    public void setColor(String color){
        this.color=color;
    }
    public void setFilled(boolean filled){
        this.filled=filled;
    }
    public String toString(){
        return "The Shape color is:  "+getColor()+" is Fielld?: "+isFilled()+".";
    }

    public abstract double calculateArea();

    public abstract double calculatCircumfrence();
}
