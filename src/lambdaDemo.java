@FunctionalInterface
interface StringCheck{
    boolean test(String text);
}
public class lambdaDemo {
    void main(){
        StringCheck s1=(text)->!text.isEmpty();
        StringCheck s2=(text)->text.startsWith("Java");
        System.out.println("Is not empty: "+s1.test("Java programming"));
        System.out.println("Starts with java: "+s2.test("Java programming"));
    }
}

