abstract class Shape {
    abstract void calculateArea();
}
class Circle extends Shape{
    void calculateArea(){
        int radius=5;
        double area=3.14*radius*radius;
        System.out.println("Area of Circle: "+area);
    }
}
class rectangle extends Shape{
    void calculateArea(){
        int length=10;
        int breadth=5;
        System.out.println("Area of Rectangle: "+(length*breadth));
    }
}
class Abstracctex{
    public static void main(String[] args) {
        Circle c=new Circle();
        c.calculateArea();
        rectangle r=new rectangle();
        r.calculateArea();
    }

}
