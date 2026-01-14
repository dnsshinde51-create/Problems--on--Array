package problems;

//even number in an array

public class QQ6 {
	
	public static void main(String[] args) {
		
		int[] num = {26,44,55,32,46,77,88,92};
		
		for(int i = 0; i < num.length; i++) {
			if(num[i] % 2 == 0) {
				System.out.println(num[i]);
			}
		}
	}

}
