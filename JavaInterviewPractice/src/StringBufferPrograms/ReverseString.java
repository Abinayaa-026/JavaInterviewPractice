
package StringBufferPrograms;

public class ReverseString {

    public static void main(String[] args) {

        String str = "Hello Java";

        StringBuffer sb = new StringBuffer(str);

        sb.reverse();

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + sb);
    }
}
