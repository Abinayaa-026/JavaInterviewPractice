package StringPrograms;

public class CountCharacter {
	public static void main(String[] args) {
		
		String str = "Jayasurya";
		char search = 'a';
		
		int count = 0;
		
		for (int i = 0; i < str.length(); i++) {
			
			if (str.charAt(i) == search) {
				count++;
			}
		}
		System.out.println("Character: " + search);
		System.out.println("Count: " + count);
	}
}
