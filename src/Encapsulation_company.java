public class Encapsulation_company {
    public static void main(String[] args){
        employee e = new employee();
        e.setEmpId(101);
        System.out.println(e.getEmpId());
    }
}
class employee{
    private int empId;
    public void setEmpId(int eId){
        empId = eId;
    }
    public int getEmpId(){
        return empId;
    }
}
