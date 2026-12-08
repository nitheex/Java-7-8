class BankAccount{
    private String accountHolder;
    private double balance;
    public String getaccountHolder(){
        return accountHolder;
    }
    public Double getbalance(){
        return balance;
    }
    public void deposit(Double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Balance amt is: "+balance);
        }
        else{
            System.out.println("Invalid Amount");
        }
    }
}
public class encapsulation {
    public static void main(String args[]){
        BankAccount ob=new BankAccount();
        ob.getbalance();
        ob.deposit(5000.00);
        ob.deposit(-5000.00);
    }
}
