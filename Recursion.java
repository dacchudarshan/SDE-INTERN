import java.util.Scanner;

public class Recursion 
{    
    private static final long NOT_COMPUTED = Long.MIN_VALUE;

    public static void printnumbersIncre(int max) 
    {
        //Termination condition
        if (max == -1) 
            return;

        //logic to handle the current data
        System.out.println(max);

        //recursive call
        printnumbersIncre(max - 1);
        
    }

    //fibonacci series using recursion
   public static long fibRecursive(int n) 
   {
        if (n <= 1) 
        {
            return n;
        }
        long previous = fibRecursive(n - 1);
        long beforePrevious = fibRecursive(n - 2);
        long result = previous + beforePrevious;
        return result;
    }

    //fibonacci series using array
    
    private static long fibMemoHelper(int n, long[] memo) 
    {
        if (n <= 1) 
        {
            return n;
        }
        if (memo[n] != NOT_COMPUTED) 
        {
            return memo[n];               
        }
        long previous = fibMemoHelper(n - 1, memo);
        long beforePrevious = fibMemoHelper(n - 2, memo);
        long result = previous + beforePrevious;
        memo[n] = result;                  
        return result;
    }

    // main method
     public static void main(String[] args) 
    {
        //printnumbersIncre( 5);

      //scanner using to take input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter fibonacci series no: ");
        int n = sc.nextInt();
       
        //fibonacci series using recursion
        long result = fibRecursive(n);
        System.out.println("Fibonacci series using recursion " + n + " is: "+result);    
      
       //fibonacci series using array
        long[] memo = new long[n + 1];
        for (int i = 0; i <= n; i++) 
        {
            memo[i] = NOT_COMPUTED;
        }
        long resultMemo = fibMemoHelper(n, memo);
        System.out.println("Fibonacci series using array" + n + " is    : "+resultMemo);
        
    }      
}
