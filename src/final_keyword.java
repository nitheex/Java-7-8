class Bank{
    final double INTEREST_RATE=6.5;
    final void showpolicy(){
        System.out.println("Standard RBI banking policy.");
    }
}
class SavingsBank extends Bank {
    void displayRate() {
        System.out.println("Rate of Interest is " + INTEREST_RATE + "%");
    }
}
final class BankLocker{
    void openLocker(){
        System.out.println("Locker opened securely");
    }
}

public class final_keyword {
    public static void main(String[] args){
    SavingsBank sb=new SavingsBank();
    sb.displayRate();
    sb.showpolicy();
    BankLocker bl=new BankLocker();
    bl.openLocker();
    }
}
