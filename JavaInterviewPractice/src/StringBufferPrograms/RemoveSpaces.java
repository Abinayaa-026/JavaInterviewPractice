package StringBufferPrograms;

public class RemoveSpaces {

    public static void main(String[] args) {

        String str = "Hello Java Programming";

        StringBuffer sb = new StringBuffer(str);

        for (int i = 0; i < sb.length(); i++) {

            if (sb.charAt(i) == ' ') {

                sb.deleteCharAt(i);

                i--;
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("After Removing Spaces: " + sb);
    }
}
