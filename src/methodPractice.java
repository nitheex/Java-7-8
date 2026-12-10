class calculator{
    public static int square(int number){
        return number*number;
    }
    public int add(int n1,int n2){
        return n1+n2;
    }
    public int add(int n1,int n2,int n3){
        return n1+n2+n3;
    }
    public void showResult(String message,int value){
        System.out.println(message+"\t"+value);
    }
}
public class methodPractice {
    public static void main(String[] args){
        int result=calculator.square(5);
        System.out.println("Square is: "+result);
        calculator c=new calculator();
        int sum1=c.add(2,5);
        int sum2=c.add(20,20,30);
        c.showResult("sum",sum1);
        c.showResult("sum",sum2);



    }
}
