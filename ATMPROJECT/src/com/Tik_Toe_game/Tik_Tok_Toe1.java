
package com.Tik_Toe_game;

import java.util.Scanner;

public class Tik_Tok_Toe1 {

	static char[][] a = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char currentplayer = 'x';

	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		while (true) {
			printboard();
			System.out.println(currentplayer + "enter the row");
			int row = Sc.nextInt();
			System.out.println(currentplayer + "enter the column");
			int col = Sc.nextInt();
			if (row < 0 || col < 0 || row > 2 || a[row][col] != ' ') {
				System.out.println("invalid move");
				continue;
			}
			a[row][col] = currentplayer;
			if (iswinner()) {
				printboard();
				System.out.println(currentplayer + "you won the game");
				break;

			}
			if (isfill()) {
				printboard();
				System.out.println("game is draw !!!");
				break;
			}
			currentplayer = (currentplayer == 'x') ? 'o' : 'x';

		}

	}

	public static void printboard() {
		System.out.println("----------");
		for (char c[] : a) {
			System.out.println("|    ");

			for (char c1[] : a) {
				System.out.println(c1 + "  | ");
			}
			System.out.println();
			System.out.println("--------");
		}

	}

	public static boolean iswinner() {
		for (int i = 0; i <= 2; i++) {
			if (a[0][i] == currentplayer && a[1][i] == currentplayer && a[2][i] == currentplayer) {
				return true;
			}
		}
		for (int i = 0; i < 2; i++) {
			if (a[i][0] == currentplayer && a[i][1] == currentplayer && a[2][2] == currentplayer) {
				return true;
			}
		}
		if (a[0][0] == currentplayer && a[1][1] == currentplayer && a[2][2] == currentplayer) {
			return true;
		}
		if (a[0][2] == currentplayer && a[1][1] == currentplayer && a[2][0] == currentplayer) {
			return true;
		}
		return false;
	}

	private static boolean isfill() {
		for (int i = 0; i <= 2; i++) {
			for (int j = 0; j <= 2; j++) {
				if (a[i][j] == ' ') {
					return false;
				}
			}
		}

		return false;
	}

}
