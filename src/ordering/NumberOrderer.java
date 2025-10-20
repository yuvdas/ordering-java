package ordering;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class NumberOrderer {
	public void numberOrderer() {
		Scanner input = new Scanner(System.in);
		System.out.println("(1)Ascending\n(2)Descending: ");//inputs sorting order
		String order = input.nextLine();//saves to order
		System.out.println("Number 1: ");//inputs number
		String n1 = input.nextLine();//saves 
		System.out.println("Number 2: ");//inputs number
		String n2 = input.nextLine();//saves 
		System.out.println("Number 3: ");//inputs number
		String n3 = input.nextLine();//saves 
		System.out.println("Number 4: ");//inputs number
		String n4 = input.nextLine();//saves 
		System.out.println("Number 5: ");//inputs number
		String n5 = input.nextLine();//saves 
		System.out.println("Number 6: ");//inputs number
		String n6 = input.nextLine();//saves 
		System.out.println("Number 7: ");//inputs number
		String n7 = input.nextLine();//saves 
		System.out.println("Number 8: ");//inputs number
		String n8 = input.nextLine();//saves 
		System.out.println("Number 9: ");//inputs number
		String n9 = input.nextLine();//saves 
		System.out.println("Number 10: ");//inputs number
		String n10 = input.nextLine();//saves 
		List<String> numbers = List.of(n1, n2, n3, n4, n5, n6, n7, n8, n9, n10);
		if (order == "1") { //if user chose ascending order
			Collections.sort(numbers);//sorts array in ascending order
		}
		if (order == "2") { //if user chose descending order
			Collections.reverse(numbers);//sorts array in descending order
		}
		System.out.println(numbers);//outputs results
	}
}
