//leetcode problem 125
//approach 3 : valid clean string using string builder
//reson: avoid creating multiple string objects while cleaning 
//time complexity: o(n)  
//space complexity: o(n)

public class isPalApprochTwo 
{
  

    //test one input string
    public static void testpalindrome(String input)
    {
        boolean result = isPalindrome(input);

        System.out.println("Input: " + input); //print input
        System.out.println("Output: " + result); //print output
        System.out.println();
    }

    //logic here -- return true if palindrome
    public static boolean isPalindrome(String input)
    {
        //step 1: convert everthing to lower case
        input = input.toLowerCase(); //madam java   

        //use string builder as it is has append() method avoid creating new string to clean the input string
        StringBuilder cleaned = new StringBuilder();

        for (int i = 0; i < input.length(); i++) 
        {
            char currentcharacter = input.charAt(i);  //pick one character from input string
            if (Character.isLetterOrDigit(currentcharacter))  //check if character is letter or digit                                    
            {
                cleaned.append(currentcharacter); //append to cleaned string 
            }
        }
        //reverse 
        StringBuilder reverseBuilder = new StringBuilder(cleaned);
        reverseBuilder.reverse(); //cleaned string is reversed
        
        //compare cleaned and reversed string
        return cleaned.toString().equals(reverseBuilder.toString()); //return true if palindrome
    }

    public static void main(String[] args) 
    {
        testpalindrome("madam");
        testpalindrome("race a car");
        testpalindrome("reciver");
        testpalindrome("hello");
        testpalindrome("A man, a plan, a canal: Panama");
        testpalindrome("No 'x' in Nixon");
    }
}