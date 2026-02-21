package com.codegnan.service;

import java.util.HashMap;

import com.codegnan.model.Account;
import com.codegnan.model.CurrentAccount;
import com.codegnan.model.Customer;
import com.codegnan.model.SavingsAccount;

public class BankeService {
	HashMap<Integer, Customer> customers = new HashMap<Integer, Customer>();
	HashMap<Integer, Account> accounts = new HashMap<Integer, Account>();
	
	public void createCustomer(int id,String name) {
		Customer customer =  new Customer(id,name);
		customers.put(id, customer);
		System.out.println("Customer Created Successfully.");
	}

	public void createAccount(int acc_no, String name, int cus_id, String type, double balance) {
		if(customers.containsKey(cus_id)) {
			if(type.equalsIgnoreCase("savings")) {
				Account account = new SavingsAccount(acc_no, name, customers.get(cus_id), balance);
				accounts.put(acc_no, account);
				System.out.println("Savings Account Created Successfully.");
			}
			else {
				if(type.equalsIgnoreCase("current")) {
					Account account = new CurrentAccount(acc_no, name, customers.get(cus_id), balance);
					accounts.put(acc_no, account);
					System.out.println("Current Account Created Successfully.");
				}
				else {
					System.out.println("Invalid Account Type..");
				}
			}
		}
		else {
			System.out.println("Invalid Customer ID..");
		}
	}

	public void deposit(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			account.deposit(amount);
			System.out.println("Amount Deposited Successfully... Current Balance : "+account.getBalance());
		}
		else {
			System.out.println("Invalid Accounr Number.");
		}
		
	}

	public void withdraw(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			if(account.withdraw(amount)) {
				System.out.println("Amount Withdrawn Successfully... Current Balance : "+account.getBalance());
			}
		}
		else {
			System.out.println("Invalid Account Number.");
		}
	}

	public void viewBalance(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			System.out.println("Account Balance is : "+account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number.");
		}
	}

	public void viewProfile(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			System.out.println("Account Details: "+account);
		}
		else {
			System.out.println("Invalid Account Number.");
		}
	}
}