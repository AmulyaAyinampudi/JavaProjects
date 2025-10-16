package com.grade;

import java.util.Scanner;

public class StudentGradesCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of subjects you have:");
		int subjects=sc.nextInt();
		System.out.println("Enter the total possible marks:");
		int total=sc.nextInt();
		int MaxMarks=total/subjects;
		int marks=0;
		int SubjectMarks=0;
		int flag=0;
		System.out.println("Enter the marks:");
		for(int i=0;i<subjects;i++) {
			SubjectMarks=sc.nextInt();
			if(SubjectMarks<=MaxMarks && SubjectMarks>=0) {
				marks+=SubjectMarks;
				SubjectMarks=0;
			}
			else {
					flag=1;
					break;
			}
		}
		if(flag!=1) {
			double average=(double)marks/(double)total;
			double percentage=average*100;
			char grade;
			if(percentage>=90)
				grade='A';
			else if(percentage>=75)
				grade='B';
			else if(percentage>=60)
				grade='C';
			else
				grade='F';
			System.out.println("Total marks = "+marks);
			System.out.println("Percentage = "+percentage);
			System.out.println("Grade = "+grade);
		}
		else {
			System.out.println("You have entered the invalid marks.Enter the marks correctly!");
		}
		sc.close();
	}
}