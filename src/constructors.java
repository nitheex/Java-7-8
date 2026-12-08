public class constructors {
    String name;
    Double price;
    constructors(String name, Double price){
        this.name=name;
        this.price=price;
        System.out.println("name "+name+" price "+price);
    }
    constructors(){
       this.name="Unknown";
       this.price=0.0;
        System.out.println("name "+name+" price "+price);
    }
    public static void main(String[] args){
        constructors ob=new constructors();
        constructors ob2=new constructors("book",500.00);

    }
}
