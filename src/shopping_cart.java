import java.util.Scanner;
public class shopping_cart {
    private String name;
    private double price;
    private int quantity;
    private double total;
    Scanner scan=new Scanner(System.in);
    public String getName(){
        System.out.print("Name: ");
        name=scan.nextLine();
        return name;
    }
    public double getPrice(){
        System.out.print("Price: ");
        price=scan.nextDouble();
        return price;
    }
    public int getQuantity(){
        System.out.print("Quantity: ");
        quantity=scan.nextInt();
        return quantity;
    }
    public double getTotal(){
        total=quantity*price;
        System.out.print("Total amount is: "+total);
        return total;
    }
    public void accept(){
        if(price>0){
            price=getPrice();
        }
        else if(quantity>0) {
            quantity = getQuantity();
        }

    }
   public void discount(){
        double discount;
        if(total>1000){
            discount=total*0.03;
            total-=discount;
            System.out.print("\nAfter discount: "+total);
        }
         else if(total>=1000&&total<=10000){
             discount=total*0.07;
            total-=discount;
            System.out.print("\nAfter discount: "+total);
        }
         else{
            System.out.print("\nThere is no discount");
        }
   }
    public static void main(String[] args){
       shopping_cart s=new shopping_cart();
        s.accept();
       s.getName();
       s.getPrice();
       s.getQuantity();
       s.getTotal();
       s.discount();
    }
}
