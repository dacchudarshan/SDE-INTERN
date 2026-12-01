public class resursion                    
{      
    public static void fun(int n)
    {
        if(n>0)
        {
            fun(n-1);
            System.out.println(n);
           
        }
    }
    public static void main(string1[] args)              
    {  
        fun(3);                 
    }                                   
}             