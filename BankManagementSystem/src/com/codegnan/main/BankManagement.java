package com.codegnan.main;

import java.util.Scanner;

import com.codegnan.service.BankeService;

public class BankManagement {

	public static void main(String[] args) {
		BankeService obj = new BankeService();
		Scanner sc = new Scanner(System.in);
		int service;
		do {
			System.out.println("Enter your Service\n"
					+ "1.Create Customer\n"
					+ "2.Create Account\n"
					+ "3.Deposit Amount\n"
					+ "4.WithDraw Amount\n"
					+ "5.View Balance\n"
					+ "6.View Account\n"
					+ "7.Exit\n"
					+ "******************************************************\n");
			service = sc.nextInt();
			switch(service) {
			case 1 -> {
				System.out.print("Enter Customer ID : ");
				int id = sc.nextInt();
				System.out.print("Enter Name : ");
				String name = sc.next();
				obj.createCustomer(id, name);
				System.out.println();
			}
			case 2 ->{
				System.out.print("Account Number : ");
				int acc_no = sc.nextInt();
				System.out.print("Enter Bank Name : ");
				String name = sc.next();
				System.out.print("Enter Customer ID : ");
				int cus_id = sc.nextInt();
				System.out.print("Enter Account Type : ");
				String type = sc.next();
				System.out.print("Enter Balance : ");
				double balance = sc.nextDouble();
				obj.createAccount(acc_no,name,cus_id,type,balance);
				System.out.println();
			}
			case 3 -> {
				System.out.print("Enter Account Number : ");
				int acc_no = sc.nextInt();
				System.out.print("Enter Amount to Deposit : ");
				double amount = sc.nextDouble();
				obj.deposit(acc_no,amount);
				System.out.println();
			}
			case 4 -> {
				System.out.print("Enter Account Number : ");
				int acc_no = sc.nextInt();
				System.out.print("Enter Amount to Withdraw : ");
				double amount = sc.nextDouble();
				obj.withdraw(acc_no,amount);
				System.out.println();
			}
			case 5 -> {
				System.out.println("Enter Account Number : ");
				int acc_no = sc.nextInt();
				obj.viewBalance(acc_no);
				System.out.println();
			}
			case 6 -> {
				System.out.println("Enter Account Number : ");
				int acc_no = sc.nextInt();
				obj.viewProfile(acc_no);
				System.out.println();
			}
			case 7 -> System.out.println("Thankyou for Visiting....\nByeeee.......");
			default -> System.out.println("Invalid Service...........");
			}
		}while(service!=7);
	}

}
