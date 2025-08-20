
public class Practice_employee_Salary {
    static class Employee{
        protected String name;
        protected double baseSalary;
        public Employee(){

        }
        public Employee(String name,double baseSalary){
            this.name = name;
            this.baseSalary = baseSalary;
        }
        public double calculateTotalSalary(){
            return baseSalary;
        }
        public void displayInfo(){
            System.out.println("Employee Name: "+name);
            System.out.println("Base Salary: "+baseSalary);
            System.out.println("Total Salary: "+calculateTotalSalary());
            System.out.println("-----------");
        }
    }
    static class Manager extends Employee {
        private double bonus;
        public Manager(String name,double baseSalary,double bonus){
            super(name,baseSalary);
            this.bonus = bonus;
        }
        public double calculateTotalSalary(){
            return baseSalary+bonus;
        }
    }
    static class Developer extends Employee{
        private int overtimeHours;
        private double overtimeRate;
        public Developer(String name, double baseSalary ,int overtimeHours,double overtimeRate){
            super(name,baseSalary);
            this.overtimeHours = overtimeHours;
            this.overtimeRate = overtimeRate;
        }
        public double calculateTotalSalary(){
            return baseSalary + (overtimeRate * overtimeHours);
        }
    }
    public static void main(String[] args){
        Employee e1 = new Employee("Ankush Jain",30000);
        Manager m1 = new Manager("Jatin Jain",50000,15000);
        Developer d1 = new Developer("Vidit Jain",40000,20,500);
        System.out.println("Employee Salary Details:");
        e1.displayInfo();
        m1.displayInfo();
        d1.displayInfo();
    }
}
