package com.Tik_Toe_game;

public class User {

	private String name;
	private int accnumber;
	private int pin;
	private double bal;
	


	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(String name, int accnumber, int pin, double bal) {
		super();
		this.name = name;
		this.accnumber = accnumber;
		this.pin = pin;
		this.bal = bal;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccnumber() {
		return accnumber;
	}

	public void setAccnumber(int accnumber) {
		this.accnumber = accnumber;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}


}
