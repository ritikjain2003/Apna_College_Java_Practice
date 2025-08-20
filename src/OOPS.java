class Pen{
    String color;
    String type;

    public void write(){
        System.out.println("writing something");
    }
    public void printColor(){
        System.out.println(this.color);
    }
    public void type(){
        System.out.println(this.type);
    }
}

class Student{
    String name;
    int age;

    public void getInfo(){
        System.out.println("the name of ths Student is "+ this.name);
        System.out.println("the age of ths Student is "+ this.age);

    }
}
public class OOPS {
    public static void main(String [] args){
//        Pen pen1 = new Pen();
//        pen1.color = "Blue";
//        pen1.type = "gel";
//
//        Pen pen2 = new Pen();
//        pen2.color = "black";
//        pen2.type = "ballPoint";
//
//        pen1.printColor();
//        pen1.type();
//        pen2.printColor();
//        pen2.type();

        Student s1 = new Student();
        s1.name ="Aman";
        s1.age = 24;
        s1.getInfo();

        Student s2 = new Student();
        s2.name = "Shradha";
        s2.age = 22;
        s2.getInfo();

    }
}
