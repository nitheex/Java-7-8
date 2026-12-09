interface Taxable{
    public void calculateTax();
}
abstract class Employee{
    final String Company_name="platform 3 solutions";
    abstract void Emp_details();
    private String name;
    private int id;
    private double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public double getSalary(){
        return salary;
    }
    public void bonus(){
        if(salary>0){
            salary*=0.2;
            System.out.println("Bonus amt: "+salary);
        }
        else{
            System.out.println("No bonus");
        }
    }
}
class full_time extends Employee implements Taxable{
    @Override
    void Emp_details(){
        String name = getName();
        int id = getId();
        System.out.println("Name: "+name+" ID: "+id);
    }
    full_time(int id, String name, double salary) {
        super(id,name,salary);
    }
    public void calculateTax(){
        double salary = getSalary();
        double tax=salary*0.10;
        System.out.println("Salary "+salary);
        System.out.println("Tax to pay "+tax);
    }
}
class intern extends Employee implements Taxable{
    @Override
    void Emp_details(){
        String name = getName();
        int id = getId();
        double salary = getSalary();
        System.out.println("Name: "+name+" ID: "+id);
    }
    intern(int id, String name,double salary) {
        super(id,name,salary);
    }
    public void calculateTax(){
        System.out.println("No salary.So,no need to pay tax.");
    }
}


public class PayrollSystem {
    public static void main(String[] args){
        full_time f=new full_time(1,"aaaa",35000.00);
        f.Emp_details();
        f.calculateTax();
        f.bonus();
        System.out.println("\n");
        intern i=new intern(2,"Nitheesh",0.00);
        i.Emp_details();
        i.calculateTax();

    }
}