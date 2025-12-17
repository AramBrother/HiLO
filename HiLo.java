package Hilo;

import java.util.Scanner;

public class HiLo {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String playAgain = "";

		do {

			int theNumber = (int)(Math.random() * 100 + 1);
			//System.out.println(theNumber);
			int guess = 0;

			while (guess != theNumber) {

				System.out.println("Выберите число от 1 до 100");
				guess = scan.nextInt();
				if (guess < theNumber)
					System.out.println(guess + " Это слишком мало, попробуйте еще раз! ");
				else if (guess > theNumber)
					System.out.println(guess + " Это слишком много, попробуйте еще раз!");
				else 
					System.out.println(guess + " Правильно, вы ПОБЕДИЛИ! ");
			}
			System.out.println("Начать заново? (y/n)" );

			playAgain = scan.next();
		} while (playAgain.equalsIgnoreCase("y"));

		System.out.println("Спасибо за игру, До свидания!");
		scan.close();

	}

}

