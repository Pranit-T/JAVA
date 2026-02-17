//Employee info
public class EXP_1 {
    int salary = 50000;
    String name = "Pranit Tiwari";
    String dept = "IT";
    int id = 12345;
    double grossSalary = (salary + (salary * 0.5) + (salary * 0.3) + (salary * 0.1));
    double HRA = salary * 0.5;
    double DA = salary * 0.3;
    double TA = salary * 0.1;

    public void display() {
        System.out.println("------------EMPLOYEE DETAILS------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);  
        System.out.println("Salary: " + salary);
        System.out.println("HRA: " + HRA);
        System.out.println("DA: " + DA);
        System.out.println("TA: " + TA);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("---------------------------------------");
    }

    public static void main(String[] args) {
        EXP_1 emp = new EXP_1();
        emp.display();
        
    }
}