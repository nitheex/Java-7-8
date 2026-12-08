public class class_objects {
    String name;
    int marks;
    void checkresults(){
        System.out.println(name);
        if(marks>=40){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
    }
    public static void main(String[] args){
        class_objects ob=new class_objects();
        ob.name="Nitheesh";
        ob.marks=98;
        ob.checkresults();

    }
}
