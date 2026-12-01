//algorithm steps (sudocode) for approach 3
//left = 0;
//right = l-1;
//while(l<r)
//ignore non leters from left
//ignore non letters from right
//compare 
//if (diff)
//return false
//move the both pointers
//return true
//class: String class
//tc: o(n)  n = length of input string
//sc: o(1)  no extra space used
//-----------------------------------------------------------------------------------------

//leetcode problem 125
//approach 3 : best approach using string and two pointer
//reason : only traverse is required , no extra objects
//tc: o(n)  n = length of input string
//sc: o(1)  no extra space used
public class isPalApprochThree 
{
    //test one string here
    public static void testpalindrome(String input)
    {
        boolean answer = isPalindrome(input);

        System.out.println("Input: " + input); //print input
        System.out.println("Output: " + answer); //print output
        System.out.println();
    }

    //logic here -- return true if palindrome
    public static boolean isPalindrome(String input)
    {
        //step 1: convert everthing to lower case
        input = input.toLowerCase(); //madam java   

        //two pointer approach start here
        int left = 0;
        int right = input.length() - 1; 

        while(left < right)//overall traversal
        {
            //step 1: ignore non letters from left
            while(left < right && !Character.isLetterOrDigit(input.charAt(left))) //ignore non letters from left
            {
                left++; //move left pointer to right
            }

            //step 2: ignore non letters from right
            while(left < right && !Character.isLetterOrDigit(input.charAt(right))) //ignore non letters from right
            {
                right--; //move right pointer to left
            }

            //step 3: compare characters
            if(input.charAt(left) != input.charAt(right)) //compare left and right characters
            {
                return false; //not a palindrome
            }

            //step 4: move both pointers
            left++;
            right--;
        }
        return true; //is a palindrome
    }


    public static void main(String[] args) 
    {
        testpalindrome("Madam");
        testpalindrome("");
        testpalindrome("hello");
        testpalindrome("GaDaG");
        testpalindrome("12321");
        testpalindrome("No 'x' in Nixon");
        testpalindrome("A man, a plan, a canal: Panama");
        testpalindrome("race a car");
        testpalindrome("A1@b#b@1a");
    }
    
}
