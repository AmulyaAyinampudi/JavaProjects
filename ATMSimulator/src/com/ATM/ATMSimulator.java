package com.ATM;

import java.util.Scanner;

public class ATMSimulator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int balance=0;
		int choice,amount;
		do {
			System.out.println("ATM MACHINE");
			System.out.println("---------------------");
			System.out.println("1.Check Balance");
			System.out.println("2.Deposit Amount");
			System.out.println("3.Withdraw Amount");
			System.out.println("4.Exit");
			System.out.println("Choose an option:");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Your current balance is: "+balance);
				break;
			case 2:
				System.out.println("Enter the amount you want to deposit:");
				amount=sc.nextInt();
				if(amount>0) {
					balance+=amount;
					System.out.println("Amount deposited successfully.");
				}
				else
					System.out.println("Invalid amount.deposit unsuccessfull.");
				break;
			case 3:
				System.out.println("Enter the amount you want to withdraw:");
				amount=sc.nextInt();
				if(amount<=balance) {
					if(amount>0) {
						balance-=amount;
						System.out.println("Amount withdrawn successfully.");
					}
					else
						System.out.println("Invalid amount.Withdrawl unsuccessfull.");
				}
				else {
					System.out.println("Balance is insufficient.");
				}
				break;
			case 4:
				System.out.println("Thankyou for choosing the ATM Simulator!");
				System.out.println("-------------------------------------------");
				break;
			default:
				System.out.println("Invalid choice.Choose a valid choice.");
			}
		}
		while(choice!=4);
		sc.close();
	}
}