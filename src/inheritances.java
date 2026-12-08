class inheritance {
 String name;
 inheritance(String name){
    this.name=name;
 }
    void introduce(){
        System.out.println("Hi, I am "+ name);
    }
}
class developer extends inheritance{
           String skill;
           developer(String name,String skill){
              super(name);
               this.skill=skill;
           }
           @Override
           void introduce(){
               super.introduce();
               System.out.println("I code in " + skill);
           }

}
public class inheritances {
public static void main(String args[]) {
    developer d = new developer("Nitheesh","Java");
    d.introduce();
}
}
