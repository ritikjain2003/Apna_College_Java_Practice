public class Practice_Student_info {
    private String name;
    private int age;
    private int rollNumber;
    Practice_Student_info(String name, int age,int rollNumber){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }
    public void display_studentDetails(){
        System.out.println("Name : "+name+" || "+"Age : "+age+" || "+"Roll Number : "+rollNumber);
    }
    public static void main(String[] args){
        Practice_Student_info S1 = new Practice_Student_info("Jatin",20,2345);
        Practice_Student_info S2 = new Practice_Student_info("Vidit",23,2346);
        Practice_Student_info S3 = new Practice_Student_info("Ankush",24,2347);
        S1.display_studentDetails();
        S2.display_studentDetails();
        S3.display_studentDetails();
    }
}
