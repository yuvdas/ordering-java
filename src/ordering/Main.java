package ordering;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int choice; //input for converter
		boolean on = true; //enables loop
		Scanner input = new Scanner(System.in);
		NumberOrderer callNumberOrderer = new NumberOrderer();//imports TemperatureConverter
		WordOrderer callWordOrderer = new WordOrderer();//imports CurrencyConverter
		SentenceOrderer callSentenceOrderer = new SentenceOrderer();//imports VolumeConverter
		while (on == true) {
			System.out.println("Ordering\n(1)Number sorter\n(2)Letters of a word sorter\n(3)Words in a sentence sorter\n(4)exit\n");
			choice = input.nextInt();//saves to unitEntered
			if (choice == 1) {
				callNumberOrderer.numberOrderer();
			}
			if (choice == 2) {
				callWordOrderer.wordOrderer();
			}
			if (choice == 3) {
				callSentenceOrderer.sentenceOrderer();
			}
			else if (choice != 1 && choice != 2 && choice != 3){
				System.out.println("Invalid input\n"); //reports invalid input
			}
		}
	}
}
