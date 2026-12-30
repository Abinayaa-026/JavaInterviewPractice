package StringBuilderPrograms;

public class RemoveSpaces {

    public static void main(String[] args) {

        String str = "Hello Java Programming";

        StringBuilder sb = new StringBuilder(str);

        for (int i = 0; i < sb.length(); i++) {

            if (sb.charAt(i) == ' ') {

                sb.deleteCharAt(i);

                i--;
            }
        }

        System.out.println("Original: " + str);
        System.out.println("After Removing Spaces: " + sb);
    }
}