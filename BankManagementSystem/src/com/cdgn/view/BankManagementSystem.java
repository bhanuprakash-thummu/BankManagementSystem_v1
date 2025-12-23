package com.cdgn.view;

import java.util.Scanner;

import com.cdgn.service.BankService;

public class BankManagementSystem {

	public static void main(String[] args) {
		BankService bank = new BankService();
		Scanner sc = new Scanner(System.in);
		int service = 0;
		do {
		System.out.println("Enter your service: \n"
				+ "****************************\n"
				+ "1. Create Customer\n"
				+ "2. Create Account\n"
				+ "3. Withdraw\n"
				+ "4. Deposit\n"
				+ "5. Chech Balance\n"
				+ "6. View Account Details\n"
				+ "7. View All Accounts \n"
				+ "****************************");
		service = sc.nextInt();
		switch (service) {
		case 1:{
			System.out.println("Enter id: ");
			int id = sc.nextInt();
			System.out.println("Enter Name: ");
			String name = sc.next();
			bank.createCustomer(id,name);
			
			break;
		}
		case 2:{
			System.out.println("Enter Account_id: ");
			int acc_id = sc.nextInt();
			System.out.println("Enter customer id: ");
			int cus_id = sc.nextInt();
			System.out.println("Enter account type: ");
			String type = sc.next();
			System.out.println("Enter balance: ");
			double balance = sc.nextDouble();
			bank.createAccount(acc_id,cus_id,type,balance);
			
			break;
		}

		case 3:{
			System.out.println("Enter Account id: ");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to withdraw: ");
			double amount = sc.nextDouble();
			bank.withdraw(acc_no,amount);
			break;
		}
		
		case 4:{
			System.out.println("Enter Account id");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to deposit: ");
			double amount = sc.nextDouble();
			bank.deposit(acc_no,amount);
			break;
		}
		
		case 5:{
			System.out.println("Enter account id: ");
			int acc_no=sc.nextInt();
			bank.checkBalance(acc_no);
		}
		
		case 6:{
			System.out.println("Enter account id: ");
			int acc_no = sc.nextInt();
			bank.viewAccount(acc_no);
			break;
		}
		
		case 7:{
			
			bank.viweAllAccounts();
			break;
		}
		
		case 8:{
			System.out.println("******* Thank you for visiting us *******");
		}
		
		default:
			break;
		}
		}while(service!=8);

	}

}
