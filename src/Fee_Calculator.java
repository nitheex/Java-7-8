import java.util.Scanner;

class student{
    String name="Nitheesh";
    int id=106;
    int basic_fee=15000;
}
class school extends student {
    int add_fee = 5000;

    void calculate() {
        int total = basic_fee + add_fee;
        System.out.print("Name :" + name + "\nFee :" + total);
    }
}
class college extends  student {
    int add_fee = 10000;

    void calculate() {
        int total = basic_fee + add_fee;
        System.out.print("Name :" + name + "\nFee :" + total);
    }
}
class hostel extends student {
    int add_fee = 150000;

    void calculate() {
        int total = basic_fee + add_fee;
        System.out.print("Name :" + name + "\nFee :" + total);
    }
}
public class Fee_Calculator {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter category: ");
        String category=scan.next();
        school ob=new school();
        college ob1=new college();
        hostel ob2=new hostel();
        if(category.equals("sch")){
            ob.calculate();
        }
        else if(category.equals("col")){
            ob1.calculate();

        }
        else if(category.equals("hos")){
            ob2.calculate();
        }
        else{
            System.out.println("wrong details...");
        }
    }

}
