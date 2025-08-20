public class constructor1 {
    String name;
    int emp_id;
    constructor1(String name,int emp_id){
        this.name=name;
        this.emp_id=emp_id;
    }
//    public static void main(String[] args){
//        constructor1 e1 = new constructor1("Jatin",2000233);
//        constructor1 e2 = new constructor1("Ritik",2232832);
//        constructor1 e3 = new constructor1("Vidit",2443243);
//        System.out.println("Employee 1 : "+e1.name+" "+e1.emp_id);
//        System.out.println("Employee 2 : "+e2.name+" "+e2.emp_id);
//        System.out.println("Employee 3 : "+e3.name+" "+e3.emp_id);
//    }
}
class person{
    void eat(){
        System.out.println("It can eat");
    }
    void sleep(){
        System.out.println("It can sleep");
    }
}
class Man extends person{
    void run(){
        System.out.println("It can run");
    }
    public static void main(String[] args){
        Man aman = new Man();
        aman.run();
        aman.eat();
        aman.sleep();
    }
}
