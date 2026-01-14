package problems;

//smallest element in array 

public class QQ7 {
	
	public static void main(String[] args) {
		
		int[] number = {2,3,4,5,65,6,7};
		
		int small = number[0];
		
		for (int i = 0; i < number.length; i++) {
			if (number[i] < small) {
				small = number[i];
			}
		}
		System.out.println(small);
	}

}
