package com.Games;

import java.util.ArrayList;

public class Test {

	public static void main(String[] args) {

		Player p1 = new Player("vasavi", false);
		Player p2 = new Player("divya", false);
		Player p3 = new Player("vamsi", false);
		Player p4 = new Player("daddy", false);
		Player p5 = new Player("mummy", false);

		ArrayList<Player> ar = new ArrayList<Player>();
		ar.add(p1);
		ar.add(p2);
		ar.add(p3);
		ar.add(p4);
		ar.add(p5);
		// SnakeAndLadderforMulti.play(ar);
		SnakeAndLadderforMulti V = new SnakeAndLadderforMulti();
		V.play(ar);

	}

}
