package problems;

//Write a program to find the sum of all integers of an array

public class QQ3 {
	
	public static void main(String[] args) {
		
		int[] number = {2,3,4,5,6,7,89,8};
		
		int sum = 0;
		
		for (int i = 0; i < number.length; i++) {
		    sum = sum + number[i];
		}
		
		System.out.println(sum);
	}

}
