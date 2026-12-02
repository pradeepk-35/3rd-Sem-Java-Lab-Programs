package java_Lab;

import java.util.Scanner;

enum Department {
	CSE, ISE, ECE, MECH
}

public class DepartmentDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Dept name ");
		String name = sc.nextLine();
		
		Department dept = Department.valueOf(name);
		System.out.println("Selected dept : " + dept);
		
		sc.close();
		
	}
}
