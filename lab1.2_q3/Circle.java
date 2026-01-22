
public class Circle extends Shape{
    private double radius;
    private Point center;

    public Circle(double radius,double x,double y){
        super("circle");
        this.radius = radius;
        this.center = new Point(x,y);
    }

    public double getRadius()
    {
        return radius;
    }

    public Point getCenter()
    {
        return center;
    }

    public void setRadius(double Radius){
        this.radius = radius;
    }

    public void setCenter(Point center){
        this.center= center;
    }

    public double getArea(){
        return Math.PI * radius;
    }

    public String tostring(){
        return "center=" + center.toString() + "radius=" + radius + "Area=" +getArea();
    }
}