package problems;

import java.util.Scanner;

//Create an array of size 5 take value from user and display them

public class QQ2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Numbers");
		int[] num = new int[5];
		
		for(int i = 0; i < num.length; i++) {
			num[i] = sc.nextInt();
		}
		
		for(int i = 0; i < num.length; i++) {
			System.out.println(num[i]);
		}
	}

}
