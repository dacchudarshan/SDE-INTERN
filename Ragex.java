public class Ragex 
{
    //1, ragex dot
    //dot matches any character except new line 
    public static void matchesExample(String args[])
    {
        String str = "a";
        System.out.println(str.matches(".")); //any character
    }

    //2, [abc] true for a or b or c
    public static void characterClassExample(String args[])
    {
        String str = "a";
        System.out.println(str.matches("[abc]")); 
    }

    //3, [abc][v2] need for chars like av, az,bv,bz cv, and
    public static void characterClassExample2(String args[])
    {
        String str = "a";
        System.out.println(str.matches("[abc][xyz]")); 
    }   

    //4, [^abc] true for any char except a or b or c
    public static void characterClassExample3(String args[])
    {
        String str = "a";
        System.out.println(str.matches("[^abc]"));
    }   

    //5, [a-z 1-7] true for any char from a to z
    public static void characterClassExample4(String args[])
    {
        String str = "a";
        System.out.println(str.matches("[a-z1-7]"));
    }

    //6, A|B true for A or B
    public static void orExample(String args[])
    {
        String str = "a";
        System.out.println(str.matches("A|B"));
    }

    //7, xz 
    public static void andExample(String args[])
    {
        String str = "xz";
        System.out.println(str.matches("x&z"));
    }
    public static void main(String[] args) 
    {
        matchesExample(args);
        characterClassExample(args);
        characterClassExample2(args);
        characterClassExample3(args);
        characterClassExample4(args);
        orExample(args);
        andExample(args);
    }
}
