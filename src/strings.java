public class strings {
    public static void main(String[] args){
        String str="   Java Developer   ";

        //string basics

        // .trim()
        String trim=str.trim();
        System.out.println(trim);
        //.touppercase()
        String upper=str.toUpperCase();
        System.out.println(upper);
        //.contains()
        boolean ress=upper.contains("Java");
        System.out.println(ress);
        //.length()
        int Length=trim.length();
        System.out.println(Length);

        //string builders and buffers
        StringBuilder sb=new StringBuilder("coding");
        sb.append(" is fun");
        sb.reverse();
        System.out.println(sb);

        //
        String temp=sb.toString();
        sb.reverse();
        if(temp.equals(sb.toString())){
            System.out.print("true");
        }
        else{
            System.out.print("false");
        }

    }
}
