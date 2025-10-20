package ordering;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class WordOrderer {
	public void wordOrderer() {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a word to be ordered: ");//inputs
		String word = input.nextLine();//saves to word
		System.out.println("(1)Ascending\n(2)Descending: ");//inputs sorting order
		int order = input.nextInt();//saves to order
		System.out.println(order);//outputs result		
		char[] wordChar = word.toCharArray();//converts string to character array
		Arrays.sort(wordChar);//puts wordList in ascending order
		if (order == 1) { //if user chose ascending order
			String sortedWord = new String(wordChar);//casts array to string
			System.out.println(sortedWord);//outputs result
		}
		if (order == 2) { //if user chose descending order
			int index = wordChar.length - 1;//index of last item in list
			String result = "";
			for (int i = 0; i < wordChar.length; i++) { //for every item in wordChar
				result = result + wordChar[index];//saves
				index -= 1;//increments
			}
			System.out.println(result);//outputs result	
		}
	}
}
