package StringBufferPrograms;

public class PalindromeString {

    public static void main(String[] args) {

        String str = "madam";

        StringBuffer sb = new StringBuffer(str);

        sb.reverse();

        String reversed = sb.toString();

        if (str.equals(reversed)) {

            System.out.println(str + " is a Palindrome");

        } else {

            System.out.println(str + " is not a Palindrome");
        }
    }
}
