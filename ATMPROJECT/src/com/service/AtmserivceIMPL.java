package com.service;

import java.util.Scanner;

public class AtmserivceIMPL implements Atmserviceinterface {

	public User user;
	static Scanner sc = new Scanner(System.in);

	AtmserivceIMPL(User user) {
		this.user = user;
	}

	@Override
	public void checkbalence() {
		System.out.println("your current balence is:" + user.getBal());
	}

	@Override
	public void deposite() {
		System.out.println("enter amount for deposite!!");
		double amount = sc.nextDouble();
		double updatedamount = user.getBal() + amount;

		user.setBal(updatedamount);
		checkbalence();
	}

	@Override
	public void withdrow() {
		System.out.println("enter amount for withdraw!!");
		double amount = sc.nextDouble();
		if (amount < user.getBal()) {
			double updatedamount = user.getBal() - amount;
			user.setBal(updatedamount);
			checkbalence();
		} else {
			System.out.println("insufficient balenceee sorryyy!!!!!!!!!!!");
		}
	}

	@Override
	public void changePin() {
		System.out.println("enter your old pin:");
		int oldpin = sc.nextInt();
		if (oldpin == user.getPin()) {
			System.out.println("enter your new PIN::");
			int newpin = sc.nextInt();
			if (newpin != user.getPin()) {
				user.setPin(newpin);
			} else {
				System.out.println("your new pin and old pin is same broooo!!!!!!!!!");
			}
		} else {
              System.out.println("old pin not matched try again");
		}
	}

}
