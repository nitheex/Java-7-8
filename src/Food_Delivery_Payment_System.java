abstract class paymentMethod{
    abstract void validatePayment();
    abstract void makePayment();
}
interface status{
    void payment_details();
}
class CashOnDelivery extends paymentMethod implements status{
    @Override
    public void validatePayment(){
        System.out.println("Payment validated successfully...");
    }
    @Override
    void makePayment(){
        System.out.println("make payment successfully...");
    }
    @Override
    public void payment_details(){
        System.out.println("payment method-cash on delivery");
    }
}
class UPIPayment extends paymentMethod implements status{
    @Override
    void validatePayment(){
        System.out.println("Payment validated successfully...");
    }
    @Override
    void makePayment(){
        System.out.println("make payment successfully...");
    }
    @Override
    public void payment_details(){
        System.out.println("payment method-UPI ");
    }
}
class CardPayment extends paymentMethod implements status{
    @Override
    void validatePayment(){
        System.out.println("Payment validated successfully...");
    }
    @Override
    void makePayment(){
        System.out.println("make payment successfully...");
    }
    @Override
    public void payment_details(){
        System.out.println("payment method- Card");
    }

}
public class Food_Delivery_Payment_System {
    public static void main(String[] args){
        CashOnDelivery c=new CashOnDelivery();
        c.validatePayment();
        c.makePayment();
        c.payment_details();
        UPIPayment u=new UPIPayment();
        u.validatePayment();
        u.makePayment();
        u.payment_details();
        CardPayment ca=new CardPayment();
        ca.validatePayment();
        ca.makePayment();
        ca.payment_details();

    }
}
