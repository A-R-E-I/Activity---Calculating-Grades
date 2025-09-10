package Activity_CalculatingGrades;

import java.util.Scanner;

public class CalcGrades {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter name of the course: ");
		String name = input.nextLine();
		
		System.out.print("Enter the average amount of time spent on the course per week in minutes: ");
		int time = input.nextInt();
		
		System.out.print("Enter hw grade 1: ");
		int num1 = input.nextInt();
		
		System.out.print("Enter hw grade 2: ");
		int num2 = input.nextInt();
		
		System.out.print("Enter hw grade 3: ");
		int num3 = input.nextInt();
		
		System.out.print("Enter hw grade 4: ");
		int num4 = input.nextInt();
		
		System.out.print("Enter quiz grade 1: ");
		double quiz1 = input.nextInt();
		
		System.out.print("Enter quiz grade 2: ");
		double quiz2 = input.nextInt();
		
		System.out.print("Enter final exam grade: ");
		double exam = input.nextInt();
		
		int hours = time/60;
		int minutes = time % 60;
		
		double totalHW = num1 + num2 + num3 + num4;
		double totalQ = quiz1 + quiz2;
		
		double AveHW = totalHW/4;
		double AveQ = totalQ/2;
		
		double weightedHW = (AveHW/100) * 0.35;
		double weightedQ = (AveQ/100) * 0.15;
		double weightedExam = (exam/100) * 0.50;
		
		double overall = weightedHW + weightedQ + weightedExam;
		int overallgrade = (int) (overall * 100);
		
		System.out.println("Course name: " + name);
		System.out.println("Average time spent for the course in a week: " + hours + "hr " + minutes + "m");
		System.out.println("HW Average: " + AveHW);
		System.out.println("Quiz Average: " + AveQ);
		System.out.println("Final Exam Grade: " + exam);
		System.out.println("Overall Grade: " + overallgrade);

	}

}


