class AreaCalculator{
    AreaCalculator(int side){
        System.out.println("Area of the square is: "+ (side*side));
    }
    AreaCalculator(int length,int breadth){
        System.out.println("Area of the rectangle is: "+ (length*breadth));
    }
}
class Animal{
    void sound(){
        System.out.println("Sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog is barking");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat is Meowing");
    }
}
public class polymorphism {
    public static void main(String[] args) {
        AreaCalculator ob1 = new AreaCalculator(20);
        AreaCalculator ob2 = new AreaCalculator(5, 8);
        Dog d = new Dog();
        d.sound();
        Cat c = new Cat();
        c.sound();
    }
}