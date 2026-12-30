package ConditionsInsideLoops;

public class PalindromeNumbers {
	
	public static void main(String[] args) {
		
		for (int num = 1; num <= 1000; num++) {
			
			int temp = num;
			int reverse = 0;
			
			while (temp > 0) {
				
				int digit = temp % 10;
				
				reverse = reverse * 10 + digit;
				
				temp = temp / 10;
			}
			if (num == reverse) {
				System.out.println(num);
			}
		}
	}
}
