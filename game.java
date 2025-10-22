package hellowork;

import java.util.Scanner;

public class game {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		
		
		while(true) {
			
			int lives = 3;
			String answer;
			
			while(lives > 0) {
				System.out.println("Who is the first programmer in the world? ");
				System.out.print("Answer: ");
				answer = scan.nextLine();
		
				if(answer.equalsIgnoreCase("Ada Lovelace")) { 
					System.out.println("Congratulations, you are correct!");
					break;
			
				
				}
				else{
					lives--;
					System.out.println("Wrong answer. ");
					System.out.println("Lives = " + lives);
				}
		
				}
			if(lives <= 0) {
				System.out.println("Game over.");
				}
			
		System.out.print("Do you want to try again? ");
		String response = scan.nextLine();
		if(response.equalsIgnoreCase("yes")) {
			System.out.println("Proceed to game.");
			System.out.println(" ");
			continue;
		}else {
			System.out.println("You choose to exit the game.");
			break;
		}
		}
		
		
	
		
		
	}

}
