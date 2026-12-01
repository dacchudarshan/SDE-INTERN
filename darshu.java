// using + and - methods
public class darshu 
{
    public static void main(String[]args)
    {
        int a = 10;
        int b = 20;
        System.out.println("before swapping \na = " + a + "\n b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("after swapping \na = " + a + "\n b = " + b);
    }
    
}


//uisng * and / methods
class darshan

{
    public static void main(String[]args)
    {
        int a = 10;
        int b = 20;
        System.out.println("before swapping a = " + a + " b = " + b);

        a = a * b;
        b = a / b;
        a = a / b;
        System.out.println("after swapping a = " + a + " b = " + b);
    }
}
///using XOR method
class darshan1
{
    public static void main(String[]args)
    {
        int a = 10;
        int b = 20;

        System.out.println("before swapping a = " + a + " b = " + b);

        int temp = a;
        a = b;
        b = temp;
        System.out.println("after swapping a = " + a + " b = " + b);
    }   

}
