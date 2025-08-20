import java.sql.SQLOutput;

class Shape{
    public void area(){
        System.out.println("displays area");
    }
    String color;
}

class Triangle extends Shape{
    public void area1(int l, int h){
        System.out.println((1/2)*(l*h));
    }
}

class equilateralTriangle extends Triangle{
    public void area(int l , int h){
        System.out.println(1/2*(l*h));
    }
}

class Circle extends Shape{
    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}

public class Inheritance {
    public static void main(String[] args){
        Triangle t1 = new Triangle();
        Circle c1 = new Circle();
        t1.color = "red";
        System.out.println(t1.color);
        t1.area1(2,2);
    }
}
