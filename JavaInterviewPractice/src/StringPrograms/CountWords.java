package StringPrograms;

public class CountWords {

	public static void main(String[] args) {
		
		String str = "Jayasurya is an gentle man";
		
		String[] words = str.trim().split("\\s+");
		
		int count = words.length;
		
		System.out.println("Total Words: " + count);
	}
}
