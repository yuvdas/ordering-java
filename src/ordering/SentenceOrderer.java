package ordering;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SentenceOrderer {
	public void sentenceOrderer() {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a sentence to be ordered: ");//inputs
		String sentence = input.nextLine();//saves to word
		System.out.println("(1)Ascending\n(2)Descending: ");//inputs sorting order
		int order = input.nextInt();//saves to order
		String[] sentenceArray = sentence.split(" ");//splits sentence word in array
		List<String> sentenceList = Arrays.asList(sentenceArray);
		Collections.sort(sentenceList);//puts wordList in ascending order
		if (order == 2) { //if user chose descending order
			Collections.reverse(sentenceList);//puts list in descending order
		}
		sentenceList.forEach(System.out::println);;//outputs result
	}
}
