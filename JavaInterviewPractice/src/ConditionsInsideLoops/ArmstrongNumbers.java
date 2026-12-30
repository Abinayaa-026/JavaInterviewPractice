package ConditionsInsideLoops;

public class ArmstrongNumbers {
	
	public static void main(String[] args) {
		
		for (int num = 1; num <= 1000; num++) {
			
			int temp = num;
			int sum = 0;
			int digits = 0;
			
			int n = num;
			
			while (n > 0) {
				digits++;
				n = n / 10;
			}
			n = num;
			
			while (n > 0) {
				
				int digit = n % 10;
				
				int power = 1;
				
				for (int i = 1; i <= digits; i++) {
					power = power * digit;
				}
				sum = sum + power;
				
				n = n / 10;
			}
			if (sum == temp) {
				System.out.println(temp);
			}
		}
	}
}
