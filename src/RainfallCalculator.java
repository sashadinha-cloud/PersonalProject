import java.util.Scanner;

public class RainfallCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner  =new Scanner(System.in);
		System.out.println("====Average Calculator===");
		System.out.println("Enter marks for subject 1");
		double subject1=scanner.nextDouble();
		System.out.println("Enter marks for subject 2");
		double subject2=scanner.nextDouble();
		System.out.println("Enter marks for subject 3");
		double subject3=scanner.nextDouble();
		
		//Calculate the total and average
		double total= subject1 + subject2 + subject3;
		double averageMarks= total/3;
		
		//DIsplay the results
		System.out.println("");
		System.out.println("Total Marks:"+total);
		System.out.println("AverageMarks"+ averageMarks);
		
		scanner.close();
	}

}
