package com.Games;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadders {

			public static void main(String[] args) {
				
				Random rd=new Random();
				Scanner scn = new Scanner(System.in);
				int position=0;
				Map<Integer,Integer> ladder=new HashMap();
				ladder.put(10, 50);
				ladder.put(21, 76);
				ladder.put(35, 97);
				ladder.put(88, 91);
				
				Map<Integer,Integer> snakes=new HashMap();
				snakes.put(54, 5);
				snakes.put(98, 1);
				snakes.put(90, 9);
				snakes.put(80, 30);
				while(position<100) {
					
					System.out.println("user please roll the dice");
					scn.nextLine();
					int rdvalue = rd.nextInt(6)+1;
					System.out.println("Dice value is : "+rdvalue);
					position+=rdvalue;
					
					if(position>100) {
						position-=rdvalue;
					}
					for(int n:ladder.keySet()) {
						if(n==position) {
							Integer value = ladder.get(n);
							System.out.println("you won scratch card your moving to "+position+" to "+value);
							position=value;
						}
					}
					for(int n:snakes.keySet()) {
						if(n==position) {
							Integer value = snakes.get(n);
							System.out.println("shock ayava ur moving to "+position+" to "+value);
							position=value;
						}
					}
					System.out.println("your current position is : "+position);
					
					
					if(position==100) {
						System.out.println("you won the game ");
					}
				}
				
			}
			
		

}


