package Variables_DataTypes;

public class StudentMarks {
	public static void main(String[] args) {
		
		int tamil = 85;
		int english = 90;
		int maths = 95;
		int science = 80;
		int social = 90;
		
		int total = tamil + english + maths + science + social;
		
		double average = total / 5.0;
		
		double percentage = (total / 500.0) * 100;
		
		System.out.println("Tamil: " + tamil);
		System.out.println("English: " + english);
		System.out.println("Maths: " + maths);
		System.out.println("Science: " + science);
		System.out.println("Social: " + social);
		
		System.out.println("Total: " + total);
		System.out.println("Average: " + average);
		System.out.println("Percentage: " + percentage + "%");
	}
}
