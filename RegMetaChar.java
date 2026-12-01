public class RegMetaChar 
{
    //1, \d --matches one digit
    public static void demomatchoneDigit()
    {
        String a = "8";
        System.out.println(a.matches("\\d")); //true
        System.out.println("A".matches("\\d")); //false
    }

    //2, \w -- matches one word character
    public static void demomatchoneWordChar()
    {
        System.out.println("A".matches("\\w")); //true
        System.out.println("9".matches("\\w")); //true
        System.out.println("@".matches("\\w")); //false
        System.out.println("_".matches("\\w")); //true
    }

    //3, \D -- matches one non-digit character
    public static void demomatchoneNonDigitChar()
    {
        System.out.println("A".matches("\\D")); //true
        System.out.println("5".matches("\\D")); //false
    }

    //4, \s -- matches one whitespace character
    public static void demomatchoneWhitespaceChar()
    {
        System.out.println(" ".matches("\\s")); //true 
        System.out.println("A".matches("\\s")); //false
    }

    //5, \S -- matches one non-whitespace character
    public static void demomatchoneNonWhitespaceChar()
    {
        System.out.println("A".matches("\\S")); //true
        System.out.println(" ".matches("\\S")); //false
    }

    //6, \W -- matches special characters(non-word characters)
    public static void demomatchoneSpecialChar()
    {
        System.out.println("@".matches("\\W")); //true
        System.out.println("#".matches("\\W")); //true
        System.out.println("A".matches("\\W")); //false
    }   

    //quantifier -- tell how many chars to match
    //1, star quantifier(*) -- 0 or more
    public static void demostarquantifier()
    {
        String s1 = "abcbbaac";
        String s2 = "";
        String s3 = "abc7";
        System.out.println(s1.matches("[abc]*")); //true
        System.out.println(s2.matches("[abc]*")); //true
        System.out.println(s3.matches("[abc]*")); //false
    }

    //2, plus quantifier(+) -- 1 or more
    public static void demoplusquantifier()
    {
        String s1 = "abc";
        String s2 = "";
        String s3 = "aaabbb";
        System.out.println(s1.matches("[abc]+")); //true
        System.out.println(s2.matches("[abc]+")); //false
        System.out.println(s3.matches("[abc]+")); //true
    }

    //3, exact quantifier({n}) -- exactly n times
    public static void demoexactquantifier()
    {
        String s1 = "abc";
        String s2 = "ab";
        String s3 = "abcd";
        System.out.println(s1.matches("[abc]{3}")); //true
        System.out.println(s2.matches("[abc]{3}")); //false
        System.out.println(s3.matches("[abc]{3}")); //false
    }

    //4, {min,max} -- check within the range
    public static void demominmaxquantifier()
    {
        String s1 = "abccba";
        String s2 = "ab";
        String s3 = "abccbaaa";
        System.out.println(s1.matches("[abc]{3,7}")); //true
        System.out.println(s2.matches("[abc]{3,7}")); //false
        System.out.println(s3.matches("[abc]{3,7}")); //false
    }

    //5, question mark quantifier(?) -- 0 or 1
    public static void demoqmquantifier()
    {
        String s1 = "ac";
        String s2 = "abc";
        String s3 = "abbc";
        System.out.println(s1.matches("[ab?c]")); //true
        System.out.println(s2.matches("[ab?c]")); //true
        System.out.println(s3.matches("[ab?c]")); //false

        System.out.println(s3.matches("[abb?c]")); //true
        System.out.println(s2.matches("[ab?b?c]")); //true
    }

    public static void main(String[] args) 
    {
        System.out.println("1, \\d --matches one digit");
        demomatchoneDigit();
        System.out.println();

        System.out.println("2, \\w -- matches one word character");
        demomatchoneWordChar();
        System.out.println();

        System.out.println("3, \\D -- matches one non-digit character");
        demomatchoneNonDigitChar();
        System.out.println();

        System.out.println("4, \\s -- matches one whitespace character");
        demomatchoneWhitespaceChar();
        System.out.println();

        System.out.println("5, \\S -- matches one non-whitespace character");
        demomatchoneNonWhitespaceChar();    
        System.out.println();

        System.out.println("6, \\W -- matches special characters(non-word characters)");
        demomatchoneSpecialChar();
        System.out.println();

        System.out.println("Quantifier -- tell how many chars to match");
        System.out.println("1, star quantifier(*) -- 0 or more");
        demostarquantifier();   
        System.out.println();

        System.out.println("2, plus quantifier(+) -- 1 or more");
        demoplusquantifier();
        System.out.println();

        System.out.println("3, exact quantifier({n}) -- exactly n times");
        demoexactquantifier();
        System.out.println();

        System.out.println("4, {min,max} -- check within the range");
        demominmaxquantifier();
        System.out.println();

        System.out.println("5, question mark quantifier(?) -- 0 or 1");
        demoqmquantifier();
        System.out.println();
    }   
}
