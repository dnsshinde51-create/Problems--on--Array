package problems;

//create one array and copy elemnts in another array

public class QQ_10 {
	
	public static void main(String[] args) {
		
		int[] num = {10,29,37,72,278,27,28,29};
		
		int[] copy = new int[num.length];
		
		for(int i = 0; i < num.length; i++) {
			copy[i] = num[i];
		}
		
		for(int i = 0; i < copy.length; i++) {
			System.out.println(copy[i]);
		}
		
		
	}

}
