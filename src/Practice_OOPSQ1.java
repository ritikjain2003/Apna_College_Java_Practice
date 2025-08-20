public class Practice_OOPSQ1 {
//    static class Student{
//        private String name;
//        private int rollNumber;
//        private int marks;
//
//        public Student(String name, int rollNumber,int marks){
//            this.name=name;
//            this.rollNumber=rollNumber;
//            this.marks=marks;
//        }
//        public void displayDetails(){
//            System.out.println("Name: "+name);
//            System.out.println("Roll_Number: "+rollNumber);
//            System.out.println("Marks: "+marks);
//        }
//        public void checkResult(){
//            if(marks>=40){
//                System.out.println("Result : Passes");
//                System.out.println("------------");
//            }
//            else{
//                System.out.println("Result : Failed");
//                System.out.println("------------");
//            }
//        }
//    }
//    public static void main(String[] args){
//        Student s1 = new Student("Ritik Jain",258,92);
//        Student s2 = new Student("Ankush jain",201,34);
//        Student s3 = new Student("Vidit jain",213,56);
//        s1.displayDetails();
//        s1.checkResult();
//        s2.displayDetails();
//        s2.checkResult();
//        s3.displayDetails();
//        s3.checkResult();
//    }
    static class rectangle{
        int length;
        int width;
        rectangle(int length,int width){
            this.length = length;
            this.width = width;
        }
        public void calculate_area(){
            System.out.println("Area of Rectangle: "+length*width);
        }
        public void calculate_perimeter(){
            System.out.println("Perimeter of Rectangle: "+2*(length+width));
        }
        public void display(){
            calculate_area();
            calculate_perimeter();
            System.out.println("---------");
        }
    }
    public static void main(String[] args){
        rectangle r1 = new rectangle(5,2);
        rectangle r2 = new rectangle(6,10);
        r1.display();
        r2.display();
    }
}
