package Exception;

public class Arithmetic_ex {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;


//        try{
//            int c=a/b;
//            System.out.println(c);
//        } catch (ArithmeticException e){
//            System.out.println(e);
//        }
        try {
            int c = a / b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            // detailed Explaination
            e.printStackTrace();
            //short Description
            System.out.println("you can not divide by zero"+e.toString());
            //get message only
            System.out.println("you can not divide by zero"+e.getMessage());
        } finally {
            System.out.println("Finnaly block Exceuted");
        }
    }
}
