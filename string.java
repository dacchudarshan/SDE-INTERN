public class string 
{
    //1, using trim() method
  public static void trimExample(String args[])
    {
        String str = "  Hello World!  ";
        System.out.println(str);
        System.out.println(str.trim());
    }

    //2, using split() method
    public static void splitExample(String args[])
    {
        String str = "Hello World!";
        String[] arrOfStr = str.split(" ", 2);
        for (String a : arrOfStr)
            System.out.println(a);      
    }

    //3, using substring begin at index 0
    public static void substringExample1(String args[])
    {
        String str = "JAVA";
        System.out.println(str.substring(0, 3));
    }

    //4, substring begin and end or substring range
    public static void substringExample(String args[])
    {
        String str = "JAVA";
        System.out.println(str.substring(0, 3));
    }

    //5, replace() method
    public static void replaceExample(String args[])
    {
        String str = "Java Programming!";
        System.out.println(str.replace("Programming", "Java"));
    }

    //start with()
    //end with()
    //index of() -> return index 
    //last index of()

    //6, index of last index of
    public static void indexOfExample(String args[])
    {
        String web = "www.google.com";
        System.out.println(web.indexOf("."));
    }

    //7, last index of
    public static void lastIndexOfExample(String args[])
    {
        String web = "www.google.com";
        System.out.println(web.lastIndexOf(".",4));
    } 
    //(difference, real life situation, which to use when)
    //concat() method
    //join ()method




    public static void main(String args[])
    {
        trimExample(args);
        splitExample(args);
        substringExample1(args);
        substringExample(args);
        replaceExample(args);
        indexOfExample(args);
        lastIndexOfExample(args);
    }
}
