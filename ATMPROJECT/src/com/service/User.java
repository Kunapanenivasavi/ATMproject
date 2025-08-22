package com.service;

public class User {
	private String name;
	private long accno;
	private int pin;
	private double bal;
	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public User(String name, long accno, int pin, double bal) {
		super();
		this.name = name;
		this.accno = accno;
		this.pin = pin;
		this.bal = bal;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", accno=" + accno + ", pin=" + pin + ", bal=" + bal + "]";
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getAccno() {
		return accno;
	}
	public void setAccno(long accno) {
		this.accno = accno;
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
