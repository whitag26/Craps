import java.util.Scanner;

public class Craps {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String playAgain;

		int losses = 0;
		int wins = 0;

		// do while is so it plays again when the user says yes to play again
		do {
			// opening roll - 2 rolls, each are numbers 1 -6
			int roll1 = (int) (Math.random() * (6 - 1 + 1) + 1);
			int roll2 = (int) (Math.random() * (6 - 1 + 1) + 1);
			int total1 = roll1 + roll2;
			int total2 = 0;

			// output
			System.out.println("\nOpening Rolls:\n\tThe rolls were " + roll1 + ", " + roll2 + ". The total is " + total1);

			// checking to see if the number is 2, 3 or 12
			if(total1 == 2 || total1 == 3 || total1 == 12) {
				System.out.println("\tYou lost");
				losses++;

			}

			// checking to see if the number is 7 or 11
			else if (total1 == 7 || total1 == 11) {
				System.out.println("\tYou win!");
				wins++;
			}

			// The Point - any other number
			else {
				while(total1 != total2 && total2 != 7) {
					roll1 = (int) (Math.random() * (6 - 1 + 1) + 1);
					roll2 = (int) (Math.random() * (6 - 1 + 1) + 1);
					total2 = roll1 + roll2;
					System.out.println("\nThe Point:\n\tThe rolls were " + roll1 + ", " + roll2 + ". The total is " + total2);

					// checking to see if the number is 7
					if(total2 == 7) {
						System.out.println("\tYou lose");
						losses++;
					}
					// if the original roll is the new roll
					else if(total2 == total1) {
						System.out.println("\tYou win!");
						wins++;
					}

				}

			}
			System.out.print("Do you want to play again? (Y/N)");
			playAgain = sc.nextLine();

		} while(playAgain.equalsIgnoreCase("y"));

		// if the answer is no
		if(playAgain.equalsIgnoreCase("n")) {
			System.out.println("Wins: " + wins + "\nLosses: "  + losses);
		}

	}

}
