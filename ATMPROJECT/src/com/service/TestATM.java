package com.service;

import java.util.Scanner;

public class TestATM {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		User user = new User("vasavi", 123456, 123, 100000);
		System.out.println("------------welcome to  ATM servicess--------");
		System.out.println("enter your accno:");
		long accno = sc.nextLong();
		if (accno == user.getAccno()) {
			for (int i = 1; i <= 3; i++) {
				System.out.println("please enter PIN no");
				int pin = sc.nextInt();

				if (pin == user.getPin()) {

					ATMserivices(user);
					break;
				} 
				else if(i==3&&pin!=user.getPin()) {
					System.out.println("thanks for visiting our bank!! come againn!!!!!!!");

					System.out.println("out off servicee");
				}
				else {
					System.out.println("incurrect!!!!!!!!!!!! you have: "+( 3-i)+" chances left" );
				}
			}

		} else {
			System.out.println("account does not exists ");
		}
	}

	public static void ATMserivices(User user) {
		Atmserviceinterface atm = new AtmserivceIMPL(user);

		System.out.println("hiiii hello welcome to bank ::" + user.getName());
		boolean status = true;
		while (status) {
			System.out.println("our services:");
			System.out.println("---------------------------------------------");
			System.out.println("1.checkBalence");
			System.out.println("2.Deposite");
			System.out.println("3.Withdrow");
			System.out.println("4.changePIN");
			System.out.println("5.Exit");
			System.out.println("choose one option!!!!!!!!!!!!!");
			int option = sc.nextInt();
			switch (option) {
			case 1: {
				atm.checkbalence();
				break;
			}
			case 2: {
				atm.deposite();
				break;
			}
			case 3: {
				atm.withdrow();
				break;
			}
			case 4: {
				atm.changePin();
				break;
			}
			case 5: {
				System.out.println("thanks for visiting our bank!! come againn!!!!!!!");
				status = false;
				break;
			}
			}
		}
	}

}
