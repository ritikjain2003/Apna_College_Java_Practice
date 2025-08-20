class Studentss{
    String name;
    static String school;
}
public class StaticKeyword {
    public static void main(String [] args){
        Studentss.school = "IPS";
        Studentss student1 = new Studentss();
        student1.name = "tony";
        System.out.println(student1.school);
    }
}
