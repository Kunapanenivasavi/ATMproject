package com.Tik_Toe_game;

import java.util.Scanner;

public class Tik_Toe_Game {

	static char[][] a = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char currentplayer = 'x';

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		while (true) {
			printboard();
			System.out.println("enter row number for" + currentplayer);
			int row = sc.nextInt();
			System.out.println("enter column number for " + currentplayer);
			int column = sc.nextInt();
			a[row][column] = currentplayer;
			System.out.println(a[row][column]);

		}
	}

	static void printboard() {
		System.out.println("---------------");
		for (char[] a1 : a) {
			System.out.println("|   ");
		}
		System.out.println();
		System.out.println("---------------");
	}

}
