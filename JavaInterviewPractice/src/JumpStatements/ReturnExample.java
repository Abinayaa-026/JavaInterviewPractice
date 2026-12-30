package JumpStatements;

public class ReturnExample {
	
	static void display() {
		
		for (int i = 1; i <= 10; i++) {
			
			if (i ==5) {
				return;
			}
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		
		display();
		
		System.out.println("Program Continues");
	}
}
