
//public class myInteger {
//    int value;
//
//    public int getValue(){
//        System.out.println(value);
//        return value;
//    }
//    public void setValue(int value1){
//        this.value = value1;
//    }
//
//
//    public myInteger(int value){
//        this.value = value;
//    }
//    public int square(){
//        return value*value;
//    }
//    public void displaySquare(){
//        System.out.println("Square of value: "+square());
//    }
//    public int cube(){
//        return value*value*value;
//    }
//    public void displayCube(){
//        System.out.println("Cube of value: "+cube());
//    }
//    public static void main(String[] args){
//        myInteger o1 = new myInteger(5);
//        myInteger o2 = new myInteger(10);
//        o1.displaySquare();
//        o1.displayCube();
//        o2.displaySquare();
//        o2.displayCube();
//
//        o1.setValue(5);
//        o1.getValue();
//
//    }
//}
public class myString {
    private String value;

    // Constructor
    public myString(String value) {
        this.value = value;
    }

    // Getter
    public String getValue() {
        System.out.println("Current String: " + value);
        return value;
    }

    // Setter
    public void setValue(String newValue) {
        this.value = newValue;
    }

    // Length of string
    public int length() {
        return value.length();
    }

    // Convert to uppercase
    public String toUpper() {
        return value.toUpperCase();
    }

    // Reverse string
    public String reverse() {
        return new StringBuilder(value).reverse().toString();
    }

    // Display string details
    public void displayDetails() {
        System.out.println("String: " + value);
        System.out.println("Length: " + length());
        System.out.println("Uppercase: " + toUpper());
        System.out.println("Reverse: " + reverse());
        System.out.println("------------------");
    }

    // Main for testing
    public static void main(String[] args) {
        myString s1 = new myString("ritik");
        myString s2 = new myString("java");

        s1.displayDetails();
        s2.displayDetails();

        s1.setValue("programming");
        s1.getValue();
    }
}


