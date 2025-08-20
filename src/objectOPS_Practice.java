class objectOPS_Practice {
//    public void eat(){
//        System.out.println("I'm Eating");
//    }
//    public void run(){
//        System.out.println("I'm Running");
//    }
//    public static void main(String[] args){
//        objectOPS_Practice bujo = new objectOPS_Practice();
//        bujo.eat();
//        bujo.run();
//        Birds Sp = new Birds();
//        Sp.fly();
//    }
//}
//class Birds{
//    public void fly(){
//        System.out.println("I'm Flying");
//    }

    String color;
    int age;
    void intObj(String c ,int a){
        color = c;
        age = a;
    }
    void display(){
        System.out.println(color+" "+age);
    }
    public static void main(String[] args){
        objectOPS_Practice bujo = new objectOPS_Practice();
        bujo.intObj("black",10);
        bujo.display();
    }
}
