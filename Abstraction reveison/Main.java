abstract class Shape
{
    abstract int area();
}
class circle extends Shape
{
   int r=10;
    int area()
    {
         
        return r*r;
    }
}
class rectangle extends Shape
{
    int area()
    {
        return 10;
    }
}
public class Main
{
	public static void main(String[] args) {
		Shape s = new rectangle();
		Shape d= new circle();
		System.out.println(s.area());
		System.out.println(d.area());
	}
}
///corect version///
abstract class Shape {

    abstract void area();   // abstract method
}

class Circle extends Shape {

    double radius = 5;

    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

class Rectangle extends Shape {

    int length = 4;
    int width = 6;

    void area() {
        int result = length * width;
        System.out.println("Area of Rectangle: " + result);
    }
}

public class Main {

    public static void main(String[] args) {

        Circle c = new Circle();
        c.area();

        Rectangle r = new Rectangle();
        r.area();
    }
}
