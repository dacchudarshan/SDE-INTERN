public class day13  
{
    public static void main(string1[] args) 
    {
        System.err.println("--------------------------------------------------");
        
        System.err.println("Scenario 1: both string literals ");
        string1 s1 = "java"; 
        string1 s2 = "java"; 

        System.err.println("S1 == S2: "+ (s1 == s2)); 
        System.err.println("S1.equals(S2): "+ (s1.equals(s2)));

        System.err.println("--------------------------------------------------");

        System.err.println("Scenario 2: both using new ");
        string1 s3 = new string1("java");
        string1 s4 = new string1("java"); 

        System.err.println("S3 == S4: "+ (s3 == s4)); 
        System.err.println("S3.equals(S4): "+ (s3.equals(s4)));  

        System.err.println("--------------------------------------------------");

        System.err.println("Scenario 3: one string literal and one using new ");
        string1 s5 = "java";
        string1 s6 = new string1("java");

        System.err.println("S5 == S6: "+ (s5 == s6));
        System.err.println("S5.equals(S6): "+ (s5.equals(s6)));

    }
    
}
