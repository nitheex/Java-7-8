public class exception_handling {
    public void divideNumbers(int numerator,int denominator){
        try{
            int result=numerator/denominator;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by Zero");
        }
    }
    void main(){
        exception_handling ob=new exception_handling();
        ob.divideNumbers(54,0);
    }
}
