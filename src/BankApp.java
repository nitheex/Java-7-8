import java.util.Scanner;
class newbankAccount{
    static String bankName="state Bank";
    String holderName;
    double balance;
    newbankAccount(String holderName,double balance) {
        this.holderName=holderName;
        this.balance=balance;
    }
    public static double convertToUSD(double inrAmount){
        return inrAmount*84.0;
    }
    public double deposit(double amount,String source) {
        System.out.print("Source to deposit: ");
        Scanner scan = new Scanner(System.in);
        source = scan.next();
        if (source.equalsIgnoreCase("UPI")) {
            balance += amount;
            return balance;
        }
        else if (source.equalsIgnoreCase("cash")) {
            balance += amount;
            return balance;
        }
        else{
            return balance;
        }
    }
    public boolean withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            return true;
        }
        else{
            return false;
        }
    }
    public void printSummary(){
        System.out.println("Bank name: "+bankName+"\nHolder name: "+holderName);
        System.out.println("current balance: "+balance);
    }
}
public class BankApp {
    public static void main(String[] args){
        newbankAccount b=new newbankAccount("Nitheesh",10000.0);
        b.withdraw(2000.0);
        b.deposit(5000.0,"upi");
        double result=newbankAccount.convertToUSD(2000.0);
        System.out.println("inr - USD: "+result);
        b.printSummary();
    }
}
