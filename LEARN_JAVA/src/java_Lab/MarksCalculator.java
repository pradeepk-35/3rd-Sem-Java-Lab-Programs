package java_Lab;

import java.util.Scanner;
public class MarksCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the marks of 3 Subject ");
		String m1 = sc.next();
		String m2 = sc.next();
		String m3 = sc.next();
		
		Integer mark1 = Integer.valueOf(m1);
		Integer mark2 = Integer.valueOf(m2);
		Integer mark3 = Integer.valueOf(m3);
		
		int total = mark1 + mark2 + mark3;
		double avg = total / 3.0;
		
		System.out.println("Total marks = " + total);
		System.out.println("Average marks = " + avg);
		
		sc.close();
		
	}
}
