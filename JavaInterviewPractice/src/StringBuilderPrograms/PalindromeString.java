package StringBuilderPrograms;

public class PalindromeString {

    public static void main(String[] args) {

        String str = "madam";

        StringBuilder sb = new StringBuilder(str);

        sb.reverse();

        String reversed = sb.toString();

        if (str.equals(reversed)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}