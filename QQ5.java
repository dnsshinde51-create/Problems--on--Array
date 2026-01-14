package problems;

// Largest number in an array

public class QQ5 {
	
	public static void main(String[] args) {
		
		int[] number = {10,20,30,40,50,60};
		
		int large = number[0];
		
		for(int i = 0; i < number.length; i++) {
			if(number[i] > large ) {
				large = number[i];
			}
		}
		
		System.out.println(large);
	}

}
